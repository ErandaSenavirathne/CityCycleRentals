package com.example.citycyclerentals;
import com.example.citycyclerentals.Bike;


import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.view.View;

public class AdminDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        // Setting up the Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Button click listeners
        findViewById(R.id.btnManageBikes).setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, ManageBikesActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btnAddAdmins).setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, AddAdminActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btnAddStations).setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, AddStationsActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btnTrackBicycles).setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, TrackBicyclesActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btnLogout).setOnClickListener(v -> {
            finish(); // Close activity on logout
        });
    }
}
