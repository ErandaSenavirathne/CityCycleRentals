package com.example.citycyclerentals;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class UserDashboardActivity extends AppCompatActivity {

    private TextView tvUserName, tvUserEmail;
    private MaterialButton btnViewBikes, btnRentBike, btnSearchBikes, btnEditProfile, btnViewHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard);

        // Setup Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("User Dashboard");
        }

        // Initialize views
        tvUserName = findViewById(R.id.tvUserName);
        tvUserEmail = findViewById(R.id.tvUserEmail);
        btnViewBikes = findViewById(R.id.btnViewBikes);
        btnRentBike = findViewById(R.id.btnRentBike);
        btnSearchBikes = findViewById(R.id.btnSearchBikes);
        btnViewHistory = findViewById(R.id.btnViewHistory);
        btnEditProfile = findViewById(R.id.btnEditProfile);

        // Load user data
        loadUserData();

        // Setup button click listeners
        btnViewBikes.setOnClickListener(v -> startActivity(new Intent(this, BikeListActivity.class)));
        btnRentBike.setOnClickListener(v -> startActivity(new Intent(this, RentBikeActivity.class)));
        btnSearchBikes.setOnClickListener(v -> startActivity(new Intent(this, SearchBikesActivity.class)));
        btnViewHistory.setOnClickListener(v -> startActivity(new Intent(this, RentalHistoryActivity.class)));
        btnEditProfile.setOnClickListener(v -> startActivity(new Intent(this, EditProfileActivity.class)));

        // Setup bottom navigation
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.nav_home) {
                return true;
            } else if (item.getItemId() == R.id.nav_rentals) {
                startActivity(new Intent(UserDashboardActivity.this, RentalHistoryActivity.class));
                return true;
            } else if (item.getItemId() == R.id.nav_profile) {
                startActivity(new Intent(UserDashboardActivity.this, EditProfileActivity.class));
                return true;
            } else if (item.getItemId() == R.id.nav_logout) {
                performLogout();
                return true;
            }
            return false;
        });
    }

    private void loadUserData() {
        // Replace with actual user data retrieval (SharedPreferences/DB/API)
        tvUserName.setText("New User");
        tvUserEmail.setText("newuser@gmail.com");
    }

    private void performLogout() {
        // Clear user session
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        moveTaskToBack(true);
    }
}
