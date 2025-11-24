package com.example.smartcityguide.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "places")
public class Place {
    @PrimaryKey(autoGenerate = true)
    public int id; // ✅ Unique ID

    public String category;
    public String name;
    public double latitude;
    public double longitude;
    public String description;
    public boolean isFavorite;

    // Default constructor (needed for Room)
    public Place() {}

    // Custom constructor (for adding places manually)
    public Place(String category, String name, double latitude, double longitude, String description) {
        this.category = category;
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.description = description;
    }

    public String getCategory() { return this.category; }
    public String getName() { return this.name; }
    public double getLatitude() { return this.latitude; }
    public double getLongitude() { return this.longitude; }
    public String getDescription() { return this.description; }
}
