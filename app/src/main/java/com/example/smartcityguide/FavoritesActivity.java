package com.example.smartcityguide;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartcityguide.database.AppDatabase;
import com.example.smartcityguide.database.Place;

import java.util.List;

public class FavoritesActivity extends AppCompatActivity {

    RecyclerView recyclerFavorites;
    PlacesAdapter adapter;
    TextView tvNoFavorites;
    Button btnBackToDashboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        recyclerFavorites = findViewById(R.id.recyclerFavorites);
        tvNoFavorites = findViewById(R.id.tvNoFavorites);
        btnBackToDashboard = findViewById(R.id.btnBackToDashboard);

        recyclerFavorites.setLayoutManager(new LinearLayoutManager(this));

        loadFavorites();

        btnBackToDashboard.setOnClickListener(v -> {
            startActivity(new Intent(this, DashboardActivity.class));
        });
    }

    private void loadFavorites() {
        List<Place> favoritePlaces = AppDatabase.getInstance(this)
                .placeDao()
                .getFavoritePlaces();

        if (favoritePlaces.isEmpty()) {
            tvNoFavorites.setText("No favorite places yet!");
            recyclerFavorites.setAdapter(null);
        } else {
            tvNoFavorites.setText("Your Favorite Places");
            adapter = new PlacesAdapter(FavoritesActivity.this,
                    favoritePlaces,
                    place -> {
                        // Go to details when clicked
                        Intent intent = new Intent(FavoritesActivity.this, PlaceDetailsActivity.class);
                        intent.putExtra("place_id", place.id);
                        startActivity(intent);
                    }
            );
            recyclerFavorites.setAdapter(adapter);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFavorites(); // reload when coming back
    }
}
