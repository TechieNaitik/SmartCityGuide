package com.example.smartcityguide;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartcityguide.database.AppDatabase;
import com.example.smartcityguide.database.Place;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import java.util.ArrayList;
import java.util.List;

public class FilterPlacesActivity extends AppCompatActivity {

    FusedLocationProviderClient fusedLocationClient;
    RecyclerView recyclerView;
    PlacesAdapter adapter;
    Spinner spinnerDistance;
    Button btnDisplayLocation, btnBackToDashboard;
    TextView tvLatitude, tvLongitude;

    double userLat, userLng;
    List<Place> allPlaces;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filter_maps);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        recyclerView = findViewById(R.id.recyclerNearbyPlaces);
        spinnerDistance = findViewById(R.id.spinnerDistance);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        btnDisplayLocation = findViewById(R.id.btnDisplayLocation);
        btnBackToDashboard = findViewById(R.id.btnBackToDashboard);
        tvLatitude = findViewById(R.id.tvLatitude);
        tvLongitude = findViewById(R.id.tvLongitude);

        allPlaces = AppDatabase.getInstance(this).placeDao().getAllPlaces();

        // Spinner setup
        ArrayAdapter<CharSequence> adapterSpinner = ArrayAdapter.createFromResource(this,
                R.array.distance_intervals, android.R.layout.simple_spinner_item);
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDistance.setAdapter(adapterSpinner);

        spinnerDistance.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                int maxDistance = 1000; // default
                switch (position) {
                    case 0: maxDistance = 1000; break; // 1 km
                    case 1: maxDistance = 5000; break; // 5 km
                    case 2: maxDistance = 10000; break; // 10 km
                    case 3: maxDistance = 20000; break; // 20 km
                }
                showNearbyPlaces(maxDistance);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        // Request location
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 101);
        }
        else
            getUserLocation();

        btnDisplayLocation.setOnClickListener(view -> {
            getUserLocation();
            tvLatitude.setText("Latitude: " + userLat);
            tvLongitude.setText("Longitude: " + userLng);
        });

        btnBackToDashboard.setOnClickListener(v -> {
            startActivity(new Intent(FilterPlacesActivity.this, DashboardActivity.class));
            finish();
        });
    }

    private void getUserLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            // Request permission from user
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION},
                    1001); // arbitrary request code
            return;
        }

        fusedLocationClient.getLastLocation().addOnSuccessListener(this, location -> {
            if (location != null) {
                userLat = location.getLatitude();
                userLng = location.getLongitude();
                showNearbyPlaces(5000); // default 5km
            } else {
                Toast.makeText(this, "Cannot get location", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showNearbyPlaces(int maxDistanceMeters) {
        if (allPlaces == null) return; // safety check

        List<Place> nearby = new ArrayList<>();
        for (Place place : allPlaces) {
            float[] results = new float[1];
            Location.distanceBetween(userLat, userLng, place.latitude, place.longitude, results);
            if (results[0] <= maxDistanceMeters) {
                nearby.add(place);
            }
        }
        adapter = new PlacesAdapter(FilterPlacesActivity.this,
                nearby,
                place -> {
                    Toast.makeText(this, "Clicked: " + place.name, Toast.LENGTH_SHORT).show();
                    // Opening PlaceDetailsActivity:
                    Intent intent = new Intent(this, PlaceDetailsActivity.class);
                    intent.putExtra("place_id", place.id);
                    startActivity(intent);
        });
        recyclerView.setAdapter(adapter);
    }

    // Handle user response to permission request
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1001) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                getUserLocation(); // try again now that permission granted
            } else {
                Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
