package com.example.smartcityguide;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.room.Room;

import com.example.smartcityguide.database.AppDatabase;

public class SettingsActivity extends AppCompatActivity {

    private Switch switchTheme;
    private Spinner spinnerLanguage;
    private Button btnClearFavorites, btnProfile, btnBackToDashboard;

    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        prefs = PreferenceManager.getDefaultSharedPreferences(this);

        switchTheme = findViewById(R.id.switchTheme);
        spinnerLanguage = findViewById(R.id.spinnerLanguage);
        btnClearFavorites = findViewById(R.id.btnClearFavorites);
        btnProfile = findViewById(R.id.btnProfile);
        btnBackToDashboard = findViewById(R.id.btnBackToDashboard);

        switchTheme.setChecked(prefs.getBoolean("dark_theme", false));
        switchTheme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("dark_theme", isChecked).apply();

            AppCompatDelegate.setDefaultNightMode(
                    isChecked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
            );

            recreate(); // reload activity to apply theme
        });

        // Language selection
        spinnerLanguage.setSelection(prefs.getInt("language_index", 0));
        spinnerLanguage.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                prefs.edit().putInt("language_index", position).apply();
                // In real apps: reload UI with selected locale
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Clear favorites
        btnClearFavorites.setOnClickListener(v -> {
            new Thread(() -> {
                AppDatabase db = AppDatabase.getInstance(getApplicationContext());
                db.placeDao().clearFavorites();  // DAO method shown below
                runOnUiThread(() ->
                        Toast.makeText(SettingsActivity.this, "Favorites cleared!", Toast.LENGTH_SHORT).show()
                );
            }).start();
        });

        btnProfile.setOnClickListener(v-> {
            startActivity(new Intent(SettingsActivity.this, ProfileActivity.class));
        });

        btnBackToDashboard.setOnClickListener(v -> {
            startActivity(new Intent(this, DashboardActivity.class));
        });
    }
}
