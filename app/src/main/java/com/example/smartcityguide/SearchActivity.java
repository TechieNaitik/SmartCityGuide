package com.example.smartcityguide;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartcityguide.database.AppDatabase;
import com.example.smartcityguide.database.Place;
import com.example.smartcityguide.database.PlaceDao;

import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {

    private SearchView searchView;
    private RecyclerView recyclerView;
    private PlacesAdapter adapter;
    private PlaceDao placeDao;
    Button btnBackToDashboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        // Init views
        searchView = findViewById(R.id.searchView);
        recyclerView = findViewById(R.id.recyclerViewSearchResults);
        btnBackToDashboard = findViewById(R.id.btnBackToDashboard);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // DB init
        AppDatabase db = AppDatabase.getInstance(this);
        placeDao = db.placeDao();

        // Initially empty adapter
        adapter = new PlacesAdapter(this, new ArrayList<>(), place -> {
            // Handle click on place → open details
            Intent intent = new Intent(SearchActivity.this, PlaceDetailsActivity.class);
            intent.putExtra("place_id", place.id); // make sure Place has getId()
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);

        if(searchView.getQuery().toString().isEmpty()){
            List<Place> allPlaces = db.placeDao().getAllPlaces();
            adapter.updatePlaces(allPlaces);
        }

        btnBackToDashboard.setOnClickListener(v -> {
            startActivity(new Intent(this, DashboardActivity.class));
        });

        // SearchView listener
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {

            @Override
            public boolean onQueryTextSubmit(String query) {
                searchPlaces(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (!TextUtils.isEmpty(newText)) {
                    searchPlaces(newText);
                } else {
                    // ✅ Show all places instead of clearing
                    List<Place> allPlaces = db.placeDao().getAllPlaces();
                    adapter.updatePlaces(allPlaces);
                }
                return true;
            }
        });
    }

    private void searchPlaces(String query) {
        new Thread(() -> {
            List<Place> results = placeDao.searchPlaces("%" + query + "%");
            runOnUiThread(() -> adapter.updatePlaces(results));
        }).start();
    }
}
