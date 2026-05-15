package com.mikeshaggy.task1;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ShoppingAdapter extends RecyclerView.Adapter<ShoppingAdapter.ViewHolder> {

    private final List<ShoppingItem> items;

    public ShoppingAdapter(List<ShoppingItem> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_shopping, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ShoppingItem item = items.get(position);

        holder.checkbox.setOnClickListener(null);
        holder.checkbox.setText(item.getName());
        holder.checkbox.setChecked(item.isPurchased());
        applyStyle(holder.checkbox, item.isPurchased());

        holder.checkbox.setOnClickListener(v -> {
            boolean checked = holder.checkbox.isChecked();
            item.setPurchased(checked);
            applyStyle(holder.checkbox, checked);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    private void applyStyle(CheckBox checkbox, boolean purchased) {
        if (purchased) {
            checkbox.setPaintFlags(checkbox.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            checkbox.setPaintFlags(checkbox.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final CheckBox checkbox;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            checkbox = itemView.findViewById(R.id.checkboxItem);
        }
    }
}
