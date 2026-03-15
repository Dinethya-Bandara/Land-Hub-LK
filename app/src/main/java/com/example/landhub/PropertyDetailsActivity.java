package com.example.landhub;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class PropertyDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_property_details);

        // ================= TOOLBAR =================
        MaterialToolbar toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Property Details");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // 🔙 Back arrow click → Home
        toolbar.setNavigationOnClickListener(v -> {
            Intent intent = new Intent(
                    PropertyDetailsActivity.this,
                    HomeActivity.class
            );
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        // ================= BOTTOM NAV =================
        setupBottomNavigation();
    }

    // ================= BOTTOM NAV HANDLER =================
    private void setupBottomNavigation() {

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);

        // Highlight Home icon
        bottomNav.setSelectedItemId(R.id.nav_home);

        bottomNav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class));
                return true;
            }

            if (id == R.id.nav_add) {
                startActivity(new Intent(this, AddPropertyActivity.class));
                return true;
            }

            if (id == R.id.nav_notifications) {
                startActivity(new Intent(this, NotificationsActivity.class));
                return true;
            }

            if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }

            return false;
        });
    }
}
