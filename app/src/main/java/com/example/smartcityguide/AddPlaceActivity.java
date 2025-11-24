package com.example.smartcityguide;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartcityguide.database.AppDatabase;
import com.example.smartcityguide.database.Place;

public class AddPlaceActivity extends AppCompatActivity {

    Spinner spinnerCategory;
    EditText etName, etLatitude, etLongitude, etDescription;
    Button btnAddPlace;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_place);

        String category = getIntent().getStringExtra("category"); // ✅ get passed category

        spinnerCategory = findViewById(R.id.spinnerCategory);
        etName = findViewById(R.id.etName);
        etLatitude = findViewById(R.id.etLatitude);
        etLongitude = findViewById(R.id.etLongitude);
        etDescription = findViewById(R.id.etDescription);
        btnAddPlace = findViewById(R.id.btnAddPlace);

        String[] categories = {category};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        btnAddPlace.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String category = spinnerCategory.getSelectedItem().toString();
                String name = etName.getText().toString().trim();
                double latitude = Double.parseDouble(etLatitude.getText().toString().trim());
                double longitude = Double.parseDouble(etLongitude.getText().toString().trim());
                String description = etDescription.getText().toString().trim();

                if (category.isEmpty() || name.isEmpty() || description.isEmpty()
                        || etLatitude.getText().toString().isEmpty()
                        || etLongitude.getText().toString().isEmpty()) {
                    Toast.makeText(AddPlaceActivity.this, "All fields required!", Toast.LENGTH_SHORT).show();
                    return;
                }

                Place place = new Place(category, name, latitude, longitude, description);
                AppDatabase.getInstance(AddPlaceActivity.this).placeDao().insert(place);

                Toast.makeText(AddPlaceActivity.this, "Place added!", Toast.LENGTH_SHORT).show();
                finish(); // Go back
            }
        });
    }
}
