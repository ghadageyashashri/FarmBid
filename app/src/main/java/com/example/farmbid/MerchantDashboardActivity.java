// com/farmbid/MerchantDashboardActivity.java
package com.example.farmbid;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MerchantDashboardActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CropAdapter  adapter;
    private List<Crop>   myBidCrops;
    private TextView     tvWelcome;
    private Button       btnViewAll, btnMyBids, btnLogout;
    private boolean      showingMyBids = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_merchant_dashboard);

        User merchant = DataStore.getInstance().getCurrentUser();
        String merchantPhone = merchant != null ? merchant.getPhone() : "";
        String merchantName  = merchant != null ? merchant.getName()  : "Merchant";

        tvWelcome   = findViewById(R.id.tvWelcomeMerchant);
        btnViewAll  = findViewById(R.id.btnViewAllCrops);
        btnMyBids   = findViewById(R.id.btnMyBids);
        btnLogout   = findViewById(R.id.btnLogout);
        recyclerView = findViewById(R.id.rvMerchantCrops);

        tvWelcome.setText("Welcome, " + merchantName + " 🧑‍💼");
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Default: show all crops
        loadAllCrops(merchantPhone);

        // "View All Crops" button
        btnViewAll.setOnClickListener(v -> {
            showingMyBids = false;
            loadAllCrops(merchantPhone);
        });

        // "My Bids" button — filters crops where merchant bid
        btnMyBids.setOnClickListener(v -> {
            showingMyBids = true;
            loadMyBids(merchantPhone);
        });

        // Logout
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }

    private void loadAllCrops(String merchantPhone) {
        List<Crop> allCrops = DataStore.getInstance().getAllCrops();
        adapter = new CropAdapter(this, allCrops, (crop, position) ->
                openBidDialog(crop, position, merchantPhone,
                        DataStore.getInstance().getCurrentUser().getName()),
                merchantPhone);
        recyclerView.setAdapter(adapter);
    }

    private void loadMyBids(String merchantPhone) {
        myBidCrops = DataStore.getInstance()
                .getCropsWithBidByMerchant(merchantPhone);
        adapter = new CropAdapter(this, myBidCrops, (crop, position) ->
                openBidDialog(crop, position, merchantPhone,
                        DataStore.getInstance().getCurrentUser().getName()),
                merchantPhone);
        recyclerView.setAdapter(adapter);
    }

    private void openBidDialog(Crop crop, int position,
                               String merchantPhone, String merchantName) {
        // Find real index in full list for proper crop reference
        List<Crop> allCrops = DataStore.getInstance().getAllCrops();
        int realIndex = allCrops.indexOf(crop);

        BidDialogFragment dialog = BidDialogFragment.newInstance(
                crop.getName(), crop.getBasePrice(), realIndex);

        dialog.setOnBidSubmitListener((bidAmount, pos, phone, name) -> {
            // Store bid in the crop object
            DataStore.getInstance().getAllCrops()
                    .get(pos).placeBid(phone, name, bidAmount);

            // Refresh the current view
            if (showingMyBids) loadMyBids(merchantPhone);
            else               loadAllCrops(merchantPhone);
        });

        dialog.show(getSupportFragmentManager(), "BidDialog");
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh after returning from CropListing
        User merchant = DataStore.getInstance().getCurrentUser();
        if (merchant != null) loadAllCrops(merchant.getPhone());
    }
}