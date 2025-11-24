package com.example.smartcityguide;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartcityguide.database.AppDatabase;
import com.example.smartcityguide.database.Place;

public class EditPlaceActivity extends AppCompatActivity {

    EditText etPlaceName, etLatitude, etLongitude, etPlaceDescription;
    Button btnUpdatePlace;
    int placeId;
    Place place;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_place);

        etPlaceName = findViewById(R.id.etPlaceName);
        etLatitude = findViewById(R.id.etLatitude);
        etLongitude = findViewById(R.id.etLongitude);
        etPlaceDescription = findViewById(R.id.etPlaceDescription);
        btnUpdatePlace = findViewById(R.id.btnEditPlace);

        placeId = getIntent().getIntExtra("place_id", -1);

        if (placeId != -1) {
            place = AppDatabase.getInstance(this).placeDao().getPlaceById(placeId);

            if (place != null) {
                etPlaceName.setText(place.name);
                etPlaceDescription.setText(place.description);
            }
        }

        btnUpdatePlace.setOnClickListener(v -> {
            String updatedName = etPlaceName.getText().toString().trim();
            double updatedLat = Double.parseDouble(etLatitude.getText().toString().trim());
            double updatedLng = Double.parseDouble(etLongitude.getText().toString().trim());
            String updatedDesc = etPlaceDescription.getText().toString().trim();

            if (updatedName.isEmpty()) {
                Toast.makeText(this, "Place name cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            if (place != null) {
                place.name = updatedName;
                place.latitude = updatedLat;
                place.longitude = updatedLng;
                place.description = updatedDesc;
                AppDatabase.getInstance(this).placeDao().update(place);
                Toast.makeText(this, "Place updated successfully", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
