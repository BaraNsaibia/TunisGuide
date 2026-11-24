package com.tunisguide.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tunisguide.R;
import com.tunisguide.database.DatabaseHelper;
import com.tunisguide.models.Destination;

import java.util.ArrayList;
import java.util.List;

public class DestinationCardAdapter extends RecyclerView.Adapter<DestinationCardAdapter.ViewHolder> {

    public interface OnDestinationClickListener {
        void onDestinationClick(Destination destination);
        void onFavoriteClick(Destination destination, boolean isFavorite);
    }

    private final Context context;
    private List<Destination> items = new ArrayList<>();
    private final OnDestinationClickListener listener;

    public DestinationCardAdapter(Context context, OnDestinationClickListener listener) {
        this.context = context;
        this.listener = listener;
    }

    public void setItems(List<Destination> list) {
        this.items = (list != null) ? list : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_destination_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Destination item = items.get(position);
        holder.tvName.setText(item.getName());
        holder.tvGovernorate.setText(item.getGovernorate());
        holder.tvCategory.setText(item.getCategory());
        holder.tvShortDesc.setText(item.getShortDescription());
        holder.tvRating.setText(String.format(java.util.Locale.US, "%.1f", item.getRating()));
        holder.tvReviews.setText(" (" + formatCount(item.getReviewCount()) + ")");

        holder.ivPhoto.setImageResource(item.getImageResId());

        updateFavoriteIcon(holder.btnFavorite, item.isFavorite());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onDestinationClick(item);
        });

        holder.btnFavorite.setOnClickListener(v -> {
            boolean newState = !item.isFavorite();
            item.setFavorite(newState);
            DatabaseHelper db = DatabaseHelper.getInstance(context);
            if (newState) {
                db.addFavorite(item.getId());
                Toast.makeText(context, item.getName() + " " + context.getString(R.string.added_to_favorites), Toast.LENGTH_SHORT).show();
            } else {
                db.removeFavorite(item.getId());
                Toast.makeText(context, item.getName() + " " + context.getString(R.string.removed_from_favorites), Toast.LENGTH_SHORT).show();
            }
            updateFavoriteIcon(holder.btnFavorite, newState);
            if (listener != null) listener.onFavoriteClick(item, newState);
        });
    }

    private String formatCount(int count) {
        if (count >= 1000) {
            return String.format(java.util.Locale.US, "%.1fk", count / 1000.0);
        }
        return String.valueOf(count);
    }

    private void updateFavoriteIcon(ImageView btn, boolean isFavorite) {
        if (isFavorite) {
            btn.setImageResource(R.drawable.ic_favorite);
            btn.setColorFilter(context.getResources().getColor(R.color.heart_red));
        } else {
            btn.setImageResource(R.drawable.ic_favorite_border);
            btn.setColorFilter(context.getResources().getColor(R.color.text_muted));
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPhoto, btnFavorite;
        TextView tvName, tvGovernorate, tvCategory, tvRating, tvReviews, tvShortDesc;

        ViewHolder(View itemView) {
            super(itemView);
            ivPhoto = itemView.findViewById(R.id.ivDestinationPhoto);
            btnFavorite = itemView.findViewById(R.id.btnFavorite);
            tvName = itemView.findViewById(R.id.tvDestinationName);
            tvGovernorate = itemView.findViewById(R.id.tvGovernorate);
            tvCategory = itemView.findViewById(R.id.tvCategoryBadge);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvReviews = itemView.findViewById(R.id.tvReviews);
            tvShortDesc = itemView.findViewById(R.id.tvShortDescription);
        }
    }
}
