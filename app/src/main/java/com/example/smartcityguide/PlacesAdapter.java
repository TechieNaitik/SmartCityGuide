package com.example.smartcityguide;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartcityguide.database.AppDatabase;
import com.example.smartcityguide.database.Place;

import java.util.List;

public class PlacesAdapter extends RecyclerView.Adapter<PlacesAdapter.PlaceViewHolder> {

    private List<Place> placeList;
    private OnPlaceClickListener listener;
    private Context context;

    public interface OnPlaceClickListener {
        void onPlaceClick(Place place);
    }

    public PlacesAdapter(Context context, List<Place> placeList, OnPlaceClickListener listener) {
        this.context = context;
        this.placeList = placeList;
        this.listener = listener;
    }

    public void updatePlaces(List<Place> newPlaces) {
        this.placeList.clear();
        this.placeList.addAll(newPlaces);
        notifyDataSetChanged();
    }


    @NonNull
    @Override
    public PlaceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_place, parent, false);
        return new PlaceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaceViewHolder holder, int position) {
        Place place = placeList.get(position);
        holder.tvPlaceName.setText(place.name);
        holder.tvPlaceDesc.setText(place.description);

        // Set star based on favorite status
        holder.ivFavorite.setImageResource(place.isFavorite ?
                R.drawable.ic_star : R.drawable.ic_star_border);

        // Toggle favorite on click
        holder.ivFavorite.setOnClickListener(v -> {
            place.isFavorite = !place.isFavorite;
            AppDatabase.getInstance(v.getContext()).placeDao().update(place);
            notifyItemChanged(position);
        });

        // ✅ Open place details
        holder.itemView.setOnClickListener(v -> listener.onPlaceClick(place));

        // ✅ Delete with confirmation
        holder.btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Delete Place")
                    .setMessage("Are you sure you want to delete \"" + place.name + "\"?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        AppDatabase db = AppDatabase.getInstance(context);
                        db.placeDao().delete(place);

                        placeList.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, placeList.size());
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return placeList.size();
    }

    static class PlaceViewHolder extends RecyclerView.ViewHolder {
        TextView tvPlaceName, tvPlaceDesc;
        ImageView btnDelete, ivFavorite;

        public PlaceViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPlaceName = itemView.findViewById(R.id.tvPlaceName);
            tvPlaceDesc = itemView.findViewById(R.id.tvPlaceDesc);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            ivFavorite = itemView.findViewById(R.id.btnFavorite);
        }
    }
}
