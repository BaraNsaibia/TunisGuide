package com.tunisguide.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tunisguide.R;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.ViewHolder> {

    public interface OnCategorySelectedListener {
        void onCategorySelected(String category);
    }

    private final Context context;
    private final List<String> categories;
    private int selectedPosition = 0;
    private final OnCategorySelectedListener listener;

    public CategoryAdapter(Context context, List<String> categories, OnCategorySelectedListener listener) {
        this.context = context;
        this.categories = categories;
        this.listener = listener;
    }

    public void setSelectedCategory(String category) {
        for (int i = 0; i < categories.size(); i++) {
            if (categories.get(i).equalsIgnoreCase(category)) {
                int prev = selectedPosition;
                selectedPosition = i;
                notifyItemChanged(prev);
                notifyItemChanged(selectedPosition);
                break;
            }
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_category_chip, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String category = categories.get(position);
        holder.tvName.setText(category);

        boolean isSelected = (position == selectedPosition);
        if (isSelected) {
            holder.layoutChip.setBackgroundResource(R.drawable.bg_chip_selected);
            holder.tvName.setTextColor(context.getResources().getColor(R.color.surface_white));
        } else {
            holder.layoutChip.setBackgroundResource(R.drawable.bg_chip_unselected);
            holder.tvName.setTextColor(context.getResources().getColor(R.color.text_navy));
        }

        holder.itemView.setOnClickListener(v -> {
            int currentPos = holder.getAdapterPosition();
            if (currentPos != RecyclerView.NO_POSITION && currentPos != selectedPosition) {
                int prev = selectedPosition;
                selectedPosition = currentPos;
                notifyItemChanged(prev);
                notifyItemChanged(selectedPosition);
                if (listener != null) {
                    listener.onCategorySelected(categories.get(selectedPosition));
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        LinearLayout layoutChip;
        TextView tvName;

        ViewHolder(View itemView) {
            super(itemView);
            layoutChip = itemView.findViewById(R.id.layoutChip);
            tvName = itemView.findViewById(R.id.tvCategoryName);
        }
    }
}
