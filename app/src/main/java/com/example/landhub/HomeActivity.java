package com.example.landhub;


import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.card.MaterialCardView;

//import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;





public class HomeActivity extends AppCompatActivity {

    TextView tvWelcome;
    EditText etSearch;

    MaterialCardView card1, card2, card3, card4;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        //setContentView(R.layout.activity_home);

        // ----------- INIT VIEWS -----------
        tvWelcome = findViewById(R.id.tvWelcome);



        etSearch = findViewById(R.id.etSearch);

        card1 = findViewById(R.id.card1);
        card2 = findViewById(R.id.card2);
        card3 = findViewById(R.id.card3);
        card4 = findViewById(R.id.card4);

        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);

        // ----------- SET USER NAME -----------
        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String userName = prefs.getString("username", "User");
        tvWelcome.setText("Welcome, " + userName + "!");

        // ----------- CARD CLICK LISTENERS -----------
        card1.setOnClickListener(v -> openDetails(
                "Residential Land", "Colombo", "Rs. 2,500,000",
                "10 perches • Clear deeds", R.drawable.land1));

        card2.setOnClickListener(v -> openDetails(
                "Commercial Land", "Kandy", "Rs. 6,800,000",
                "Near main road", R.drawable.land2));

        card3.setOnClickListener(v -> openDetails(
                "Coconut Land", "Kurunegala", "Rs. 3,200,000",
                "Water & electricity available", R.drawable.land3));

        card4.setOnClickListener(v -> openDetails(
                "Beachside Land", "Galle", "Rs. 12,500,000",
                "Sea view • Ideal for villa", R.drawable.land4));

        // ----------- SEARCH FILTER -----------
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                filterCards(s.toString());
            }
        });

        // ----------- BOTTOM NAVIGATION -----------
        bottomNavigation.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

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

            return true;
        });
    }

    // ----------- OPEN DETAILS PAGE -----------
    private void openDetails(String title, String location, String price,
                             String description, int image) {

        Intent intent = new Intent(this, PropertyDetailsActivity.class);
        intent.putExtra("title", title);
        intent.putExtra("location", location);
        intent.putExtra("price", price);
        intent.putExtra("description", description);
        intent.putExtra("image", image);
        startActivity(intent);
    }

    // ----------- SEARCH FILTER METHOD -----------
    private void filterCards(String text) {
        text = text.toLowerCase();

        card1.setVisibility(text.contains("colombo") || text.isEmpty() ? View.VISIBLE : View.GONE);
        card2.setVisibility(text.contains("kandy") || text.isEmpty() ? View.VISIBLE : View.GONE);
        card3.setVisibility(text.contains("kurunegala") || text.isEmpty() ? View.VISIBLE : View.GONE);
        card4.setVisibility(text.contains("galle") || text.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
