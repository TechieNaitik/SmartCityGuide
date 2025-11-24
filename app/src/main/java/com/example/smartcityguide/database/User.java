package com.example.smartcityguide.database;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class User {
    @PrimaryKey(autoGenerate = true)
    public int id; // ✅ Unique ID

    @ColumnInfo(name = "username")
    public String username;

    @ColumnInfo(name="password")
    public String password;

    @ColumnInfo(name="email")
    public String email;
}
