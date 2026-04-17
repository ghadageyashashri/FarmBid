package com.example.farmbid;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class RoleSelectionActivity extends AppCompatActivity {

    private CardView cardFarmer, cardMerchant;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        cardFarmer = findViewById(R.id.cardFarmer);
        cardMerchant = findViewById(R.id.cardMerchant);

        // Farmer role selected
        cardFarmer.setOnClickListener(v -> {
            Intent intent = new Intent(RoleSelectionActivity.this, FarmerDashboardActivity.class);
            startActivity(intent);
            finish();
        });

        // Merchant role selected
        cardMerchant.setOnClickListener(v -> {
            Intent intent = new Intent(RoleSelectionActivity.this, MerchantDashboardActivity.class);
            startActivity(intent);
            finish();
        });
    }
}