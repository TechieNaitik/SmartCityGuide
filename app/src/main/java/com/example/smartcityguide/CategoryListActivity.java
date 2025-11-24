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
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class CategoryListActivity extends AppCompatActivity {

    RecyclerView recyclerPlaces;
    FloatingActionButton fabAddPlace;
    TextView tvCategoryTitle;
    PlacesAdapter adapter;
    Button btnBackToDashboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_list);

        tvCategoryTitle = findViewById(R.id.tvCategoryTitle);
        recyclerPlaces = findViewById(R.id.recyclerPlaces);
        fabAddPlace = findViewById(R.id.fabAddPlace);
        btnBackToDashboard = findViewById(R.id.btnBackToDashboard);
        recyclerPlaces.setLayoutManager(new LinearLayoutManager(this));

        String category = getIntent().getStringExtra("category");
        tvCategoryTitle.setText(category);

        List<Place> places = AppDatabase.getInstance(this)
                .placeDao()
                .getPlacesByCategory(category);

        // ✅ Pass click listener to adapter
        adapter = new PlacesAdapter(this, places, place -> {
            Intent intent = new Intent(CategoryListActivity.this, PlaceDetailsActivity.class);
            intent.putExtra("place_id", place.id);
            startActivity(intent);
        });

        recyclerPlaces.setAdapter(adapter);

        fabAddPlace.setOnClickListener(v -> {
            Intent intent = new Intent(CategoryListActivity.this, AddPlaceActivity.class);
            intent.putExtra("category", category);
            startActivity(intent);
        });

        btnBackToDashboard.setOnClickListener(v -> {
            startActivity(new Intent(this, DashboardActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        String category = getIntent().getStringExtra("category");
        List<Place> places = AppDatabase.getInstance(this).placeDao().getPlacesByCategory(category);

        adapter = new PlacesAdapter(this, places, place -> {
            Intent intent = new Intent(CategoryListActivity.this, PlaceDetailsActivity.class);
            intent.putExtra("place_id", place.id);
            startActivity(intent);
        });
        recyclerPlaces.setAdapter(adapter);
    }
}
