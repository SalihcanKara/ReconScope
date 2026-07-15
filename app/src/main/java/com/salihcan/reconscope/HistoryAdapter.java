package com.salihcan.reconscope;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.salihcan.reconscope.data.local.SearchEntity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.VH> {

    private List<SearchEntity> items = new ArrayList<>();

    public void setItems(List<SearchEntity> newItems) {
        this.items = newItems;
        notifyDataSetChanged(); // liste degisti, ekrani tazele
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_history, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        SearchEntity item = items.get(position);
        holder.tvQuery.setText(item.query);
        holder.tvResult.setText(item.result);
        String time = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
                .format(new Date(item.timestamp));
        holder.tvTime.setText(time);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvQuery, tvResult, tvTime;
        VH(View v) {
            super(v);
            tvQuery = v.findViewById(R.id.tvQuery);
            tvResult = v.findViewById(R.id.tvResult);
            tvTime = v.findViewById(R.id.tvTime);
        }
    }
}