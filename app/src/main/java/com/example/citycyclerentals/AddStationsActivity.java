package com.example.citycyclerentals;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class AddStationsActivity extends AppCompatActivity {
    private EditText etStationName, etStationLocation;
    private MaterialButton btnOpenMaps, btnSaveStation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_stations);

        etStationName = findViewById(R.id.etStationName);
        etStationLocation = findViewById(R.id.etStationLocation);
        btnOpenMaps = findViewById(R.id.btnOpenMaps);
        btnSaveStation = findViewById(R.id.btnSaveStation);

        btnOpenMaps.setOnClickListener(view -> openGoogleMaps());

        btnSaveStation.setOnClickListener(view -> {
            String name = etStationName.getText().toString().trim();
            String location = etStationLocation.getText().toString().trim();

            if (name.isEmpty() || location.isEmpty()) {
                Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Station Saved: " + name, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void openGoogleMaps() {
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=Bike+Rental+Station");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        if (mapIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(mapIntent);
        } else {
            Toast.makeText(this, "Google Maps is not installed", Toast.LENGTH_SHORT).show();
        }
    }
}
