package com.example.landhub;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import android.view.MenuItem;

public class HelpSupportActivity extends AppCompatActivity {

    MaterialToolbar toolbar;
    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help_support);

        // Toolbar
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Back arrow click → Settings page
        toolbar.setNavigationOnClickListener(v -> {
            Intent intent = new Intent(HelpSupportActivity.this, SettingsActivity.class);
            startActivity(intent);
            finish();
        });

        // Bottom Navigation
        bottomNavigationView = findViewById(R.id.bottomNavigation);

        bottomNavigationView.setSelectedItemId(R.id.nav_profile); // optional highlight

        bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                int id = item.getItemId();

                if (id == R.id.nav_home) {
                    startActivity(new Intent(HelpSupportActivity.this, HomeActivity.class));
                    finish();
                    return true;
                }

                if (id == R.id.nav_add) {
                    startActivity(new Intent(HelpSupportActivity.this, AddPropertyActivity.class));
                    finish();
                    return true;
                }

                if (id == R.id.nav_notifications) {
                    startActivity(new Intent(HelpSupportActivity.this, NotificationsActivity.class));
                    finish();
                    return true;
                }

                if (id == R.id.nav_profile) {
                    startActivity(new Intent(HelpSupportActivity.this, ProfileActivity.class));
                    finish();
                    return true;
                }

                return false;
            }
        });
    }
}
