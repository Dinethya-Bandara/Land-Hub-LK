package com.example.landhub;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class ProfileActivity extends AppCompatActivity {

    ImageView btnSettings;
    TextView btnEditProperty, btnDeleteProperty;
    LinearLayout layoutSettings, layoutLogout, propertyCard;
    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Initialize views
        btnSettings = findViewById(R.id.btnSettings);
        btnEditProperty = findViewById(R.id.btnEditProperty);
        btnDeleteProperty = findViewById(R.id.btnDeleteProperty);
        layoutSettings = findViewById(R.id.layoutSettings);
        layoutLogout = findViewById(R.id.layoutLogout);
        propertyCard = findViewById(R.id.propertyCard);
        bottomNavigation = findViewById(R.id.bottomNavigation);

        // ---------------- SETTINGS ICON CLICK ----------------
        btnSettings.setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, SettingsActivity.class));
        });

        // ---------------- SETTINGS CARD CLICK ----------------
        layoutSettings.setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, SettingsActivity.class));
        });

        // ---------------- EDIT PROPERTY ----------------
        btnEditProperty.setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, AddPropertyActivity.class));
        });

        // ---------------- DELETE PROPERTY (UI ONLY) ----------------
        btnDeleteProperty.setOnClickListener(v -> {
            propertyCard.setVisibility(View.GONE);
            Toast.makeText(this, "Property deleted", Toast.LENGTH_SHORT).show();
        });

        // ---------------- LOGOUT ----------------
        layoutLogout.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        // ---------------- BOTTOM NAVIGATION ----------------
        bottomNavigation.setSelectedItemId(R.id.nav_profile);

        bottomNavigation.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(ProfileActivity.this, HomeActivity.class));
                return true;
            }

            if (id == R.id.nav_add) {
                startActivity(new Intent(ProfileActivity.this, AddPropertyActivity.class));
                return true;
            }

            if (id == R.id.nav_notifications) {
                startActivity(new Intent(ProfileActivity.this, NotificationsActivity.class));
                return true;
            }

            if (id == R.id.nav_profile) {
                return true;
            }

            return false;
        });
    }
}
