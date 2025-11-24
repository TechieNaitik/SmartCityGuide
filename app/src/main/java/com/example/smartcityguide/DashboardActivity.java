package com.example.smartcityguide;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.smartcityguide.database.AppDatabase;
import com.example.smartcityguide.database.Place;

public class DashboardActivity extends AppCompatActivity {

    LinearLayout cardRestaurants, cardHotels, cardHospitals, cardATMs, cardTouristSpots;
    Button btnMap, btnPlaces, btnSearch, btnFavorites, btnSettings, btnAbout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        AppDatabase db = AppDatabase.getInstance(this);

        if (db.placeDao().getPlacesByCategory("Restaurants").isEmpty()) {
            Place p1 = new Place();
            p1.name = "Pizza Palace";
            p1.category = "Restaurants";
            p1.latitude = 28.6139;
            p1.longitude = 77.2090;
            p1.description = "Best pizzas in town!";
            db.placeDao().insertPlace(p1);

            Place p2 = new Place();
            p2.name = "Burger World";
            p2.category = "Restaurants";
            p2.latitude = 28.6140;
            p2.longitude = 77.2100;
            p2.description = "Delicious burgers and fries.";
            db.placeDao().insertPlace(p2);
        }

        cardRestaurants = findViewById(R.id.cardRestaurants);
        cardHotels = findViewById(R.id.cardHotels);
        cardHospitals = findViewById(R.id.cardHospitals);
        cardATMs = findViewById(R.id.cardATMs);
        cardTouristSpots = findViewById(R.id.cardTouristSpots);

        btnMap = findViewById(R.id.btnMap);
        btnPlaces = findViewById(R.id.btnPlaces);
        btnSearch = findViewById(R.id.btnSearch);
        btnFavorites = findViewById(R.id.btnFavorites);
        btnSettings = findViewById(R.id.btnSettings);
        btnAbout = findViewById(R.id.btnAbout);

        cardRestaurants.setOnClickListener(v -> {
            Intent i = new Intent(DashboardActivity.this, CategoryListActivity.class);
            i.putExtra("category", "Restaurants");
            startActivity(i);
        });

        cardHotels.setOnClickListener(v -> {
            Intent i = new Intent(DashboardActivity.this, CategoryListActivity.class);
            i.putExtra("category", "Hotels");
            startActivity(i);
        });

        cardHospitals.setOnClickListener(v -> {
            Intent i = new Intent(DashboardActivity.this, CategoryListActivity.class);
            i.putExtra("category", "Hospitals");
            startActivity(i);
        });

        cardATMs.setOnClickListener(v -> {
            Intent i = new Intent(DashboardActivity.this, CategoryListActivity.class);
            i.putExtra("category", "ATMs");
            startActivity(i);
        });

        cardTouristSpots.setOnClickListener(v -> {
            Intent i = new Intent(DashboardActivity.this, CategoryListActivity.class);
            i.putExtra("category", "Tourist Spots");
            startActivity(i);
        });

        btnMap.setOnClickListener(view -> {
            startActivity(new Intent(DashboardActivity.this, PlacesMapActivity.class));
        });

        btnPlaces.setOnClickListener(view -> {
            startActivity(new Intent(DashboardActivity.this, FilterPlacesActivity.class));
        });

        btnSearch.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, SearchActivity.class));
        });

        btnFavorites.setOnClickListener(v-> {
            startActivity(new Intent(DashboardActivity.this, FavoritesActivity.class));
        });

        btnSettings.setOnClickListener(view -> {
            startActivity(new Intent(DashboardActivity.this, SettingsActivity.class));
        });

        btnAbout.setOnClickListener(v-> {
            startActivity(new Intent(DashboardActivity.this, AboutActivity.class));
        });

        btnAbout.setOnLongClickListener(v-> {;
            new AlertDialog.Builder(this)
                    .setTitle("Logout")
                    .setMessage("Are you sure you want to log out?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        // clear prefs + redirect
                        getSharedPreferences("user_prefs", MODE_PRIVATE)
                                .edit()
                                .clear()  // or .remove("username")
                                .apply();

                        Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();

            return false;
        });
    }
}
