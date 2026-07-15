package com.salihcan.reconscope;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.salihcan.reconscope.data.remote.ApiClient;
import com.salihcan.reconscope.databinding.ActivityResultBinding;
import com.salihcan.reconscope.util.HashUtil;

import java.io.IOException;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import com.salihcan.reconscope.data.local.AppDatabase;
import com.salihcan.reconscope.data.local.SearchEntity;
import java.util.concurrent.Executors;

public class ResultActivity extends AppCompatActivity {

    private ActivityResultBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityResultBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        String query = getIntent().getStringExtra("query");
        binding.tvTarget.setText("Hedef: parola");
        binding.tvResult.setText("Sorgulaniyor...");

        checkPwnedPassword(query);
    }

    private void checkPwnedPassword(String password) {
        // 1) SHA-1 al, 5 + 35 olarak bol
        String sha1 = HashUtil.sha1Hex(password);
        final String prefix = sha1.substring(0, 5);
        final String suffix = sha1.substring(5);

        // 2) Sadece ilk 5 haneyi gonderiyoruz (enqueue = arka planda calisir)
        ApiClient.hibp().getRange(prefix).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                int count = 0;
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        String body = response.body().string();
                        for (String line : body.split("\r?\n")) {
                            String[] parts = line.split(":");
                            // gelen son ile bizim son eslesiyor mu?
                            if (parts.length == 2 && parts[0].equalsIgnoreCase(suffix)) {
                                count = Integer.parseInt(parts[1].trim());
                                break;
                            }
                        }
                    }
                } catch (IOException e) {
                    binding.tvResult.setText("Ag hatasi: " + e.getMessage());
                    return;
                }
                showResult(count);
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                binding.tvResult.setText("Baglanti hatasi: " + t.getMessage());
            }
        });
    }

    private void showResult(int count) {
        if (count > 0) {
            binding.tvResult.setText("SIZMIS! Bu parola bilinen sizintilarda "
                    + count + " kez gorulmus. Kullanma.");
        } else {
            binding.tvResult.setText("Temiz. Bu parola bilinen sizintilarda gorunmuyor.");
        }
        saveToHistory(count);
    }
    private void saveToHistory(int count) {
        SearchEntity entity = new SearchEntity();
        entity.query = "Parola kontrolu";                 // parolayi DEGIL, etiketi sakliyoruz
        entity.result = (count > 0) ? ("Sizmis (" + count + " kez)") : "Temiz";
        entity.timestamp = System.currentTimeMillis();

        // Room ana iplikte calisamaz -> arka planda kaydet
        Executors.newSingleThreadExecutor().execute(() ->
                AppDatabase.get(getApplicationContext()).searchDao().insert(entity));
    }

}