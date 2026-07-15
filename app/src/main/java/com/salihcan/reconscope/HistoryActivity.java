package com.salihcan.reconscope;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.salihcan.reconscope.data.local.AppDatabase;
import com.salihcan.reconscope.databinding.ActivityHistoryBinding;

import java.util.concurrent.Executors;

public class HistoryActivity extends AppCompatActivity {

    private ActivityHistoryBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHistoryBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        HistoryAdapter adapter = new HistoryAdapter();
        binding.rvHistory.setLayoutManager(new LinearLayoutManager(this));
        binding.rvHistory.setAdapter(adapter);

        // Veri tabani degisince liste kendiliginden guncellenir (LiveData)
        AppDatabase.get(this).searchDao().getAll()
                .observe(this, adapter::setItems);

        binding.btnClear.setOnClickListener(v ->
                Executors.newSingleThreadExecutor().execute(() ->
                        AppDatabase.get(getApplicationContext()).searchDao().clearAll()));
    }
}