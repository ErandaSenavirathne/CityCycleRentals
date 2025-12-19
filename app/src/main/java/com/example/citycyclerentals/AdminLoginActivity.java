package com.example.citycyclerentals;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AdminLoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        // Initialize views
        etUsername = findViewById(R.id.etAdminUsername);
        etPassword = findViewById(R.id.etAdminPassword);

        Button btnLogin = findViewById(R.id.btnAdminLoginSubmit);
        Button btnBack = findViewById(R.id.btnAdminBack);

        // Login button click listener
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateAndLogin();
            }
        });

        // Back button click listener
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Close current activity
            }
        });
    }

    private void validateAndLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        boolean isValid = true;

        // Validate username
        if (username.isEmpty()) {
            etUsername.setError("Username is required");
            isValid = false;
        }

        // Validate password
        if (password.isEmpty()) {
            etPassword.setError("Password is required");
            isValid = false;
        }

        if (isValid) {
            // Check admin credentials
            if (username.equals("admin@gmail.com") && password.equals("123456")) {
                Toast.makeText(this, "Admin Login Successful", Toast.LENGTH_SHORT).show();
                // Start admin dashboard activity
                startActivity(new Intent(this, AdminDashboardActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
