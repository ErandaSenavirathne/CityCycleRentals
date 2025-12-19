package com.example.citycyclerentals;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;

public class RentalHistoryActivity extends AppCompatActivity {

    private RecyclerView rvRentals;
    private ProgressBar progressBar;
    private LinearLayout emptyState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rental_history);

        // Initialize Views
        rvRentals = findViewById(R.id.rvRentals);
        progressBar = findViewById(R.id.progressBar);
        emptyState = findViewById(R.id.emptyState);

        // Setup RecyclerView
        rvRentals.setLayoutManager(new LinearLayoutManager(this));

        // Load rental history data (mock data for now)
        loadRentalHistory();
    }

    private void loadRentalHistory() {
        // Mock check for rental history
        boolean hasRentals = false;  // Replace with actual data fetching logic

        if (hasRentals) {
            rvRentals.setVisibility(View.VISIBLE);
            emptyState.setVisibility(View.GONE);
        } else {
            rvRentals.setVisibility(View.GONE);
            emptyState.setVisibility(View.VISIBLE);
        }
    }
}
