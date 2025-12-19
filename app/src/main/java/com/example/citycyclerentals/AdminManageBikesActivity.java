package com.example.citycyclerentals;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import java.util.ArrayList;
import java.util.List;

public class AdminManageBikesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private List<Bike> bikeList;
    private DatabaseReference databaseReference;
    private BikeAdapter bikeAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_bike);  // Assuming you have a layout for this activity

        // Initialize RecyclerView and set layout manager
        recyclerView = findViewById(R.id.recyclerViewBikes);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize the Firebase database reference
        databaseReference = FirebaseDatabase.getInstance().getReference("bikes");

        // Initialize the bike list and adapter
        bikeList = new ArrayList<>();
        bikeAdapter = new BikeAdapter(this, bikeList);
        recyclerView.setAdapter(bikeAdapter);

        // Fetch bikes from Firebase
        fetchBikesFromFirebase();
    }

    // Fetch bikes from Firebase
    private void fetchBikesFromFirebase() {
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // Clear the list first
                bikeList.clear();

                // Loop through the dataSnapshot to get each bike
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    Bike bike = snapshot.getValue(Bike.class);
                    if (bike != null) {
                        bikeList.add(bike);
                    }
                }

                // Notify the adapter that the data has changed
                bikeAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                // Handle potential errors
                Toast.makeText(AdminManageBikesActivity.this, "Failed to load bikes.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
