package com.example.smartcityguide.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PlaceDao {
    @Insert
    void insertPlace(Place place);

    @Query("SELECT * FROM places WHERE category = :category")
    List<Place> getPlacesByCategory(String category);

    @Query("SELECT * FROM places WHERE id = :id LIMIT 1")
    Place getPlaceById(int id);

    @Query("SELECT * FROM places WHERE isFavorite = 1")
    List<Place> getFavoritePlaces();

    @Query("SELECT * FROM places WHERE name LIKE :query OR description LIKE :query")
    List<Place> searchPlaces(String query);

    @Query("SELECT * FROM places")
    List<Place> getAllPlaces();

    @Query("UPDATE places SET isFavorite = 0")
    void clearFavorites();

    @Insert
    void insert(Place place);

    @Update
    void update(Place place);

    @Delete
    void delete(Place place);
}
