package com.example.farmbid;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class FarmerDashboardActivity extends AppCompatActivity {

    private Button btnAddCrop, btnMyListings, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_farmer_dashboard);

        btnAddCrop = findViewById(R.id.btnAddCrop);
        btnMyListings = findViewById(R.id.btnMyListings);
        btnLogout = findViewById(R.id.btnLogout);

        // Navigate to Add Crop screen
        btnAddCrop.setOnClickListener(v -> {
            Intent intent = new Intent(FarmerDashboardActivity.this, AddCropActivity.class);
            startActivity(intent);
        });

        // Navigate to Crop Listing (farmer's own listings)
        btnMyListings.setOnClickListener(v -> {
            Intent intent = new Intent(FarmerDashboardActivity.this, CropListingActivity.class);
            intent.putExtra("mode", "farmer"); // tells listing screen which mode to show
            startActivity(intent);
        });

        // Logout: go back to Login screen
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(FarmerDashboardActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}