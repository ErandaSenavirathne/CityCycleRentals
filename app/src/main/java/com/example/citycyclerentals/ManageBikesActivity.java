package com.example.citycyclerentals;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputLayout;

public class ManageBikesActivity extends AppCompatActivity {

    private EditText etBikeName, etBikeModel, etBikePrice;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.dialog_add_edit_bike);



        // Initialize UI components
        etBikeName = findViewById(R.id.etBikeName);
        etBikeModel = findViewById(R.id.etBikeModel);
        etBikePrice = findViewById(R.id.etBikePrice);
        btnSave = findViewById(R.id.btnAddBike);

        // Save button click listener
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveBike();
            }
        });
    }

    private void saveBike() {
        String bikeName = etBikeName.getText().toString().trim();
        String bikeModel = etBikeModel.getText().toString().trim();
        String bikePrice = etBikePrice.getText().toString().trim();

        if (bikeName.isEmpty() || bikeModel.isEmpty() || bikePrice.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Here, you can add logic to save the bike data (e.g., database, API, shared preferences)
        Toast.makeText(this, "Bike saved successfully!", Toast.LENGTH_SHORT).show();

        // Clear fields after saving
        etBikeName.setText("");
        etBikeModel.setText("");
        etBikePrice.setText("");
    }
}

