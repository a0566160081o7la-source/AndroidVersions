package com.example.androidversions;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(AndroidVersion item);
    }

    private final List<AndroidVersion> items;
    private final OnItemClickListener listener;

    public AndroidVersionAdapter(List<AndroidVersion> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);
        return new VersionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion current = items.get(position);
        holder.imgLogo.setImageResource(current.getImageResId());
        holder.tvCodeName.setText(current.getCodeName());
        holder.tvVersion.setText(current.getVersion());

        int bgColorRes = (position % 2 == 0) ? R.color.row_even : R.color.row_odd;
        holder.rowContainer.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), bgColorRes)
        );

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(current);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void updateData(List<AndroidVersion> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    static class VersionViewHolder extends RecyclerView.ViewHolder {
        ConstraintLayout rowContainer;
        ImageView imgLogo;
        TextView tvCodeName;
        TextView tvVersion;

        VersionViewHolder(@NonNull View itemView) {
            super(itemView);
            rowContainer = itemView.findViewById(R.id.rowContainer);
            imgLogo = itemView.findViewById(R.id.imgLogo);
            tvCodeName = itemView.findViewById(R.id.tvCodeName);
            tvVersion = itemView.findViewById(R.id.tvVersion);
        }
    }
}
