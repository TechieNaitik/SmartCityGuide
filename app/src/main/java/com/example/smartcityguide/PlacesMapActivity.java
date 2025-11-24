package com.example.smartcityguide;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.caverock.androidsvg.BuildConfig;
import com.example.smartcityguide.database.AppDatabase;
import com.example.smartcityguide.database.Place;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

import java.util.List;

public class PlacesMapActivity extends AppCompatActivity {

    private MapView map;
    private Spinner spinnerDistance;
    private Button btnGetLocation, btnBackToDashboard;

    private double userLat = 28.6139; // default latitude
    private double userLng = 77.2090; // default longitude

    private static final int LOCATION_PERMISSION_REQUEST = 101;
    private FusedLocationProviderClient fusedLocationClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_places_map);

        spinnerDistance = findViewById(R.id.spinnerDistance);
        btnGetLocation = findViewById(R.id.btnGetLocation);
        btnBackToDashboard = findViewById(R.id.btnBackToDashboard);

        // Configure OSMDroid
        Configuration.getInstance().setUserAgentValue(BuildConfig.APPLICATION_ID);

        map = findViewById(R.id.map);
        map.setTileSource(TileSourceFactory.MAPNIK); // shows streets
        map.setBuiltInZoomControls(true);
        map.setMultiTouchControls(true);

        // Set default location
        GeoPoint startPoint = new GeoPoint(userLat, userLng);
        map.getController().setZoom(12);
        map.getController().setCenter(startPoint);

        // Spinner setup
        String[] distances = {"1 km", "5 km", "10 km", "20 km", "50 km"};
        ArrayAdapter<String> adapterSpinner = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, distances);
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDistance.setAdapter(adapterSpinner);

        spinnerDistance.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                int maxDistanceKm = Integer.parseInt(distances[position].split(" ")[0]);
                showNearbyPlaces(maxDistanceKm * 1000); // km to meters
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        // FusedLocationProvider for real GPS
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        btnGetLocation.setOnClickListener(v -> {
            getRealLocation();
        });

        btnBackToDashboard.setOnClickListener(v -> {
            startActivity(new Intent(this, DashboardActivity.class));
        });

        // Initially show places within 5 km
        showNearbyPlaces(5000);
    }

    private void getRealLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_PERMISSION_REQUEST);
            return;
        }

        fusedLocationClient.getLastLocation().addOnSuccessListener(this, location -> {
            if (location != null) {
                userLat = location.getLatitude();
                userLng = location.getLongitude();
                Toast.makeText(this, "Location updated!", Toast.LENGTH_SHORT).show();
                showNearbyPlaces(getSelectedDistanceInMeters());
                map.getController().setCenter(new GeoPoint(userLat, userLng));
            } else {
                Toast.makeText(this, "Cannot get current location", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private int getSelectedDistanceInMeters() {
        String selected = (String) spinnerDistance.getSelectedItem();
        int km = Integer.parseInt(selected.split(" ")[0]);
        return km * 1000;
    }

    private void showNearbyPlaces(int maxDistanceMeters) {
        map.getOverlays().clear(); // remove old markers

        List<Place> places = AppDatabase.getInstance(this).placeDao().getAllPlaces();
        for (Place place : places) {
            float[] results = new float[1];
            Location.distanceBetween(userLat, userLng, place.latitude, place.longitude, results);

            if (results[0] <= maxDistanceMeters) {
                Marker marker = new Marker(map);
                marker.setPosition(new GeoPoint(place.latitude, place.longitude));
                marker.setTitle(place.name);
                marker.setSnippet(place.description);
                map.getOverlays().add(marker);
            }
        }

        // Add user location marker
        Marker userMarker = new Marker(map);
        userMarker.setPosition(new GeoPoint(userLat, userLng));
        userMarker.setTitle("You are here");
        map.getOverlays().add(userMarker);

        map.invalidate(); // refresh map
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                getRealLocation();
            } else {
                Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
