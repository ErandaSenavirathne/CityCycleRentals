package com.example.citycyclerentals;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class AddAdminActivity extends AppCompatActivity {

    private EditText etAdminUsername, etAdminPassword;
    private Button btnAddAdmin;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_admin);

        // Initialize Firebase Database
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        databaseReference = firebaseDatabase.getReference("admins");

        // Initialize UI components
        etAdminUsername = findViewById(R.id.etAdminUsername);
        etAdminPassword = findViewById(R.id.etAdminPassword);
        btnAddAdmin = findViewById(R.id.btnAddAdmin);

        // Button Click Listener
        btnAddAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addAdminToFirebase();
            }
        });
    }

    private void addAdminToFirebase() {
        String username = etAdminUsername.getText().toString().trim();
        String password = etAdminPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create unique ID for the admin
        String adminId = databaseReference.push().getKey();

        if (adminId == null) {
            Toast.makeText(this, "Failed to generate admin ID", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create Admin Object
        Admin admin = new Admin(username, password);

        // Save to Firebase with Logging
        databaseReference.child(adminId).setValue(admin)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(AddAdminActivity.this, "Admin added successfully!", Toast.LENGTH_SHORT).show();
                    etAdminUsername.setText("");
                    etAdminPassword.setText("");
                    Log.d("FirebaseSuccess", "Admin added: " + username);
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(AddAdminActivity.this, "Failed to add admin: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    Log.e("FirebaseError", "Error: " + e.getMessage());
                });
    }

    // Admin Class (Data Model)
    public static class Admin {
        public String username, password;

        public Admin() {
            // Default constructor required for Firebase
        }

        public Admin(String username, String password) {
            this.username = username;
            this.password = password;
        }
    }
}
