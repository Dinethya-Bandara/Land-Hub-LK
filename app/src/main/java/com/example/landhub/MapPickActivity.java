package com.example.landhub;

import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class MapPickActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private Marker marker;

    private double pickedLat = 0.0;
    private double pickedLng = 0.0;
    private String pickedAddress = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map_pick);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.mapFragment);

        if (mapFragment != null) mapFragment.getMapAsync(this);

        Button btnConfirm = findViewById(R.id.btnConfirmLocation);
        btnConfirm.setOnClickListener(v -> {
            if (pickedLat == 0.0 && pickedLng == 0.0) {
                Toast.makeText(this, "Tap on the map to select a location", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent data = new Intent();
            data.putExtra("lat", pickedLat);
            data.putExtra("lng", pickedLng);
            data.putExtra("address", pickedAddress);
            setResult(RESULT_OK, data);
            finish();
        });
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Default start (Colombo) - you can change this
        LatLng start = new LatLng(6.9271, 79.8612);
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(start, 12f));

        mMap.setOnMapClickListener(latLng -> {
            pickedLat = latLng.latitude;
            pickedLng = latLng.longitude;

            // Move / create marker
            if (marker == null) {
                marker = mMap.addMarker(new MarkerOptions().position(latLng).title("Selected Location"));
            } else {
                marker.setPosition(latLng);
            }

            // Optional: reverse-geocode a short address
            pickedAddress = reverseGeocode(pickedLat, pickedLng);
            if (pickedAddress != null && !pickedAddress.isEmpty()) {
                marker.setTitle(pickedAddress);
                marker.showInfoWindow();
            }
        });
    }

    private String reverseGeocode(double lat, double lng) {
        try {
            Geocoder geocoder = new Geocoder(this, Locale.getDefault());
            List<Address> list = geocoder.getFromLocation(lat, lng, 1);

            if (list != null && !list.isEmpty()) {
                Address a = list.get(0);

                // Keep it short and clean
                String sub = a.getSubLocality();
                String city = a.getLocality();
                String admin = a.getAdminArea();

                StringBuilder sb = new StringBuilder();
                if (sub != null) sb.append(sub).append(", ");
                if (city != null) sb.append(city).append(", ");
                if (admin != null) sb.append(admin);

                return sb.toString().replaceAll(", $", "");
            }
        } catch (IOException ignored) { }
        return "";
    }
}