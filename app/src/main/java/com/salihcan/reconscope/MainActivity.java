package com.salihcan.reconscope;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.salihcan.reconscope.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // ViewBinding: layout'taki id'lere binding.xxx ile erisiyoruz
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Sorgula -> girilen metni ResultActivity'ye gonder
        binding.btnSearch.setOnClickListener(v -> {
            String query = binding.etTarget.getText().toString().trim();
            if (query.isEmpty()) {
                Toast.makeText(this, "Once bir sey gir", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent i = new Intent(this, ResultActivity.class);
            i.putExtra("query", query); // veriyi ekranlar arasi tasiyoruz
            startActivity(i);
        });

        // Gecmis ve Ayarlar ekranlarina gecis
        binding.btnHistory.setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));
        binding.btnSettings.setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));
    }
}