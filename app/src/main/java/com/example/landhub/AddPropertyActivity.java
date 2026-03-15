package com.example.landhub;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class AddPropertyActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_REQUEST = 100;

    EditText etTitle, etLocation, etPrice, etSize, etDescription;
    TextView tvUseGps;

    TextView tvPickOnMap;
    Button btnPublish;
    BottomNavigationView bottomNav;

    double latitude = 0.0;
    double longitude = 0.0;

    DatabaseHelper db;

    private final androidx.activity.result.ActivityResultLauncher<Intent> mapPickerLauncher =
            registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            latitude = result.getData().getDoubleExtra("lat", 0.0);
                            longitude = result.getData().getDoubleExtra("lng", 0.0);
                            String address = result.getData().getStringExtra("address");

                            if (address != null && !address.trim().isEmpty()) {
                                etLocation.setText(address);
                            } else {
                                etLocation.setText("Lat: " + latitude + ", Lng: " + longitude);
                            }
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_property);

        db = new DatabaseHelper(this);

        // ================= BIND VIEWS =================
        etTitle = findViewById(R.id.etTitle);
        etLocation = findViewById(R.id.etLocation);
        etPrice = findViewById(R.id.etPrice);
        etSize = findViewById(R.id.etSize);
        etDescription = findViewById(R.id.etDescription);
        tvUseGps = findViewById(R.id.tvUseGps);
        btnPublish = findViewById(R.id.btnPublish);
        bottomNav = findViewById(R.id.bottomNav);
        tvPickOnMap = findViewById(R.id.tvPickOnMap);

        tvPickOnMap.setOnClickListener(v -> {
            Intent intent = new Intent(AddPropertyActivity.this, MapPickActivity.class);
            mapPickerLauncher.launch(intent);
        });

        // ================= GPS =================
        tvUseGps.setOnClickListener(v -> checkLocationPermissionAndFetch());

        // ================= SAVE PROPERTY =================
        btnPublish.setOnClickListener(v -> publishProperty());

        // ================= BOTTOM NAVIGATION =================
        bottomNav.setSelectedItemId(R.id.bottomNav);

        bottomNav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(AddPropertyActivity.this, HomeActivity.class));
                finish();
                return true;

            } else if (id == R.id.bottomNav) {
                // Already on Add Property page
                return true;

            } else if (id == R.id.nav_notifications) {
                startActivity(new Intent(AddPropertyActivity.this, NotificationsActivity.class));
                finish();
                return true;

            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(AddPropertyActivity.this, ProfileActivity.class));
                finish();
                return true;
            }

            return false;
        });
    }

    // ================= LOCATION PERMISSION =================
    private void checkLocationPermissionAndFetch() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
        ) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST
            );
        } else {
            fetchLocation();
        }
    }

    private void fetchLocation() {

        LocationManager locationManager =
                (LocationManager) getSystemService(LOCATION_SERVICE);

        if (locationManager == null) {
            Toast.makeText(this, "Location service not available", Toast.LENGTH_SHORT).show();
            return;
        }

        if (ActivityCompat.checkSelfPermission(
                this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        Location location = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
        if (location == null) {
            location = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
        }

        if (location == null) {
            Toast.makeText(this, "Unable to get location. Turn on GPS.", Toast.LENGTH_LONG).show();
            return;
        }

        latitude = location.getLatitude();
        longitude = location.getLongitude();

        // ===== Reverse Geocoding =====
        Geocoder geocoder = new Geocoder(this, Locale.getDefault());

        try {
            List<Address> addresses = geocoder.getFromLocation(latitude, longitude, 1);

            if (addresses != null && !addresses.isEmpty()) {

                Address address = addresses.get(0);

                StringBuilder addressText = new StringBuilder();

                if (address.getSubLocality() != null)
                    addressText.append(address.getSubLocality()).append(", ");

                if (address.getLocality() != null)
                    addressText.append(address.getLocality()).append(", ");

                if (address.getAdminArea() != null)
                    addressText.append(address.getAdminArea());

                etLocation.setText(addressText.toString());

            } else {
                etLocation.setText("Lat: " + latitude + ", Lng: " + longitude);
            }

        } catch (IOException e) {
            e.printStackTrace();
            etLocation.setText("Lat: " + latitude + ", Lng: " + longitude);
        }
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            String[] permissions,
            int[] grantResults
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == LOCATION_PERMISSION_REQUEST &&
                grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            fetchLocation();
        }
    }

    // ================= SAVE PROPERTY =================
    private void publishProperty() {

        String title = etTitle.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String priceText = etPrice.getText().toString().trim();
        String size = etSize.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        if (title.isEmpty() || location.isEmpty() || priceText.isEmpty()) {
            Toast.makeText(this, "Fill required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceText);
        } catch (Exception e) {
            Toast.makeText(this, "Invalid price", Toast.LENGTH_SHORT).show();
            return;
        }

        if (latitude == 0 || longitude == 0) {
            Toast.makeText(this, "Use GPS to get location", Toast.LENGTH_SHORT).show();
            return;
        }

        int userId = 1; // TEMP user (replace with logged-in user later)

        boolean success = db.insertLandAd(
                userId,
                title,
                description,
                price,
                size,
                "",
                location,
                latitude,
                longitude
        );

        if (success) {
            Toast.makeText(this, "Property added successfully", Toast.LENGTH_LONG).show();
            finish();
        } else {
            Toast.makeText(this, "Database error", Toast.LENGTH_SHORT).show();
        }
    }
}
