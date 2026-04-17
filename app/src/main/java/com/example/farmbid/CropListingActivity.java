package com.example.farmbid;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class CropListingActivity extends AppCompatActivity
        implements CropAdapter.OnBidClickListener {

    private RecyclerView recyclerViewCrops;
    private CropAdapter cropAdapter;
    private List<Crop> cropList;
    private TextView tvBack, tvCropCount;
    private String mode; // "farmer" or "merchant"

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crop_listing);

        mode = getIntent().getStringExtra("mode");
        if (mode == null) mode = "merchant";

        tvBack = findViewById(R.id.tvBack);
        tvCropCount = findViewById(R.id.tvCropCount);
        recyclerViewCrops = findViewById(R.id.recyclerViewCrops);

        tvBack.setOnClickListener(v -> finish());

        // Load dummy data
        cropList = getDummyCrops();

        // Update count
        tvCropCount.setText(cropList.size() + " crops");

        // Set up RecyclerView
        User currentUser = DataStore.getInstance().getCurrentUser();
        String currentPhone = (currentUser != null) ? currentUser.getPhone() : "";

        if ("merchant".equals(mode)) {
            cropAdapter = new CropAdapter(this, cropList, this, currentPhone);
        } else {
            cropAdapter = new CropAdapter(this, cropList);
        }
        recyclerViewCrops.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewCrops.setAdapter(cropAdapter);
    }

    // Called when merchant taps "Place Bid" button
    @Override
    public void onBidClick(Crop crop, int position) {
        // Show bid dialog
        BidDialogFragment bidDialog = BidDialogFragment.newInstance(
                crop.getName(),
                crop.getBasePrice(),
                position
        );
        bidDialog.setOnBidSubmitListener((bidAmount, pos, phone, name) -> {
            // Update the data
            if (pos < cropList.size()) {
                cropList.get(pos).placeBid(phone, name, bidAmount);
                cropAdapter.notifyItemChanged(pos);
            }
        });
        bidDialog.show(getSupportFragmentManager(), "BidDialog");
    }

    // Dummy data for testing
    private List<Crop> getDummyCrops() {
        List<Crop> list = new ArrayList<>();
        list.add(new Crop("1", "Wheat", "Rajesh Kumar", 100, 2000, "Quintal"));
        list.add(new Crop("2", "Tomato", "Sunita Patil", 50, 1500, "Kg"));
        list.add(new Crop("3", "Rice", "Mohan Singh", 200, 3000, "Quintal"));
        list.add(new Crop("4", "Onion", "Priya Deshpande", 75, 1200, "Quintal"));
        list.add(new Crop("5", "Sugarcane", "Arjun Yadav", 500, 350, "Quintal"));

        // Set some dummy bids
        list.get(0).placeBid("9999999999", "Dummy Merchant", 2200);
        list.get(2).placeBid("9999999999", "Dummy Merchant", 3100);

        return list;
    }
}