package com.example.smartcityguide;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartcityguide.database.AppDatabase;
import com.example.smartcityguide.database.User;

public class ProfileActivity extends AppCompatActivity {

    EditText etUsername, etEmail, etPassword;
    Button btnUpdate, btnBackToDashboard;

    User currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        etUsername = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnBackToDashboard = findViewById(R.id.btnBackToDashboard);

        // Get logged-in username
        String loggedInUser = getSharedPreferences("user_prefs", MODE_PRIVATE)
                .getString("username", null);
        Toast.makeText(this, "Logged in as: " + loggedInUser, Toast.LENGTH_SHORT).show();
        etUsername.setText(loggedInUser);
        // 🔹 Disable username editing
        etUsername.setEnabled(false);
        etUsername.setFocusable(false);

        if (loggedInUser != null) {
            currentUser = AppDatabase.getInstance(this).userDao().getUserByUsername(loggedInUser);
            if (currentUser != null) {
                etUsername.setText(currentUser.username);
                etEmail.setText(currentUser.email);
                etPassword.setText(currentUser.password);
            }
        }

        btnUpdate.setOnClickListener(v -> {
            if (currentUser != null) {
                currentUser.email = etEmail.getText().toString().trim();
                currentUser.password = etPassword.getText().toString().trim();

                int rows = AppDatabase.getInstance(this).userDao().update(currentUser);
                Toast.makeText(this, "Profile updated!", Toast.LENGTH_SHORT).show();

                if (rows > 0)
                    Toast.makeText(this, "Profile updated!", Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(this, "Update failed!", Toast.LENGTH_SHORT).show();
            }
        });

        btnBackToDashboard.setOnClickListener(v -> {
            startActivity(new Intent(this, DashboardActivity.class));
        });
    }
}
