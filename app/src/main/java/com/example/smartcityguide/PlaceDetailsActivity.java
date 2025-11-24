package com.example.smartcityguide;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartcityguide.database.AppDatabase;
import com.example.smartcityguide.database.Place;

public class PlaceDetailsActivity extends AppCompatActivity {

    TextView tvName, tvDesc, tvCoords;
    Button btnEditPlace;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_place_details);

        tvName = findViewById(R.id.tvName);
        tvDesc = findViewById(R.id.tvDesc);
        tvCoords = findViewById(R.id.tvCoords);
        btnEditPlace = findViewById(R.id.btnEdit);

        db = AppDatabase.getInstance(this);

        int placeId = getIntent().getIntExtra("place_id", -1);
        Place place = db.placeDao().getPlaceById(placeId);

        if (place != null) {
            tvName.setText(place.name);
            tvDesc.setText(place.description);
            tvCoords.setText("Lat: " + place.latitude + ", Lng: " + place.longitude);
        }

        btnEditPlace.setOnClickListener(v -> {
            Intent intent = new Intent(PlaceDetailsActivity.this, EditPlaceActivity.class);
            intent.putExtra("place_id", place.id);
            startActivity(intent);
        });
    }
}
