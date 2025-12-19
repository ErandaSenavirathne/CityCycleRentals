package com.example.citycyclerentals;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class AddBikeActivity extends AppCompatActivity {

    private EditText etBikeName, etBikeType, etBikeModel, etBikePrice;
    private DatabaseReference bikeDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_add_edit_bike);

        // Initialize UI elements
        etBikeName = findViewById(R.id.etBikeName);
        etBikeType = findViewById(R.id.etBikeType);
        etBikeModel = findViewById(R.id.etBikeModel);
        etBikePrice = findViewById(R.id.etBikePrice);

        // Initialize Firebase Database reference
        bikeDatabase = FirebaseDatabase.getInstance().getReference("bikes");

        // Handle the "Add Bike" button click
        findViewById(R.id.btnAddBike).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get the input values
                String name = etBikeName.getText().toString().trim();
                String type = etBikeType.getText().toString().trim();
                String model = etBikeModel.getText().toString().trim();
                double price;

                // Check for valid price input
                try {
                    price = Double.parseDouble(etBikePrice.getText().toString().trim());
                } catch (NumberFormatException e) {
                    Toast.makeText(AddBikeActivity.this, "Invalid price", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Validate input fields
                if (!name.isEmpty() && !type.isEmpty() && price > 0) {
                    // Generate unique ID for the bike
                    String id = bikeDatabase.push().getKey();
                    Bike newBike = new Bike(id, name, type, price, model);

                    // Save the bike data to Firebase
                    if (id != null) {
                        bikeDatabase.child(id).setValue(newBike)
                                .addOnCompleteListener(task -> {
                                    if (task.isSuccessful()) {
                                        Toast.makeText(AddBikeActivity.this, "Bike added successfully", Toast.LENGTH_SHORT).show();
                                    } else {
                                        Toast.makeText(AddBikeActivity.this, "Failed to add bike", Toast.LENGTH_SHORT).show();
                                    }
                                });
                        finish(); // Close the activity after successful addition
                    }
                } else {
                    Toast.makeText(AddBikeActivity.this, "Please fill all fields correctly", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // Bike class to represent bike details
    public static class Bike {
        private String id;
        private String name;
        private String type;
        private double price;
        private String model;

        // Constructor for all fields
        public Bike(String id, String name, String type, double price, String model) {
            this.id = id;
            this.name = name;
            this.type = type;
            this.price = price;
            this.model = model;
        }

        // Getters and Setters (optional, for Firebase)
        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public String getModel() {
            return model;
        }

        public void setModel(String model) {
            this.model = model;
        }
    }
}
