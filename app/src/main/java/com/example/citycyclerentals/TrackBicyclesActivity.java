package com.example.citycyclerentals;



import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class TrackBicyclesActivity extends AppCompatActivity {
    private MaterialButton btnTrackOnMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_track_bicycles);

        btnTrackOnMap = findViewById(R.id.btnTrackOnMap);

        btnTrackOnMap.setOnClickListener(view -> openBicycleLocationsOnMap());
    }

    private void openBicycleLocationsOnMap() {
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=Bike+Rental+Stations");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");

        if (mapIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(mapIntent);
        }
    }
}

