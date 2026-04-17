package com.example.farmbid;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddCropActivity extends AppCompatActivity {

    private EditText etCropName, etQuantity, etPrice, etLocation;
    private Button btnListCrop;
    private TextView tvBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_crop);

        etCropName = findViewById(R.id.etCropName);
        etQuantity = findViewById(R.id.etQuantity);
        etPrice = findViewById(R.id.etPrice);
        etLocation = findViewById(R.id.etLocation);
        btnListCrop = findViewById(R.id.btnListCrop);
        tvBack = findViewById(R.id.tvBack);

        tvBack.setOnClickListener(v -> finish());

        btnListCrop.setOnClickListener(v -> {
            String name = etCropName.getText().toString().trim();
            String qty = etQuantity.getText().toString().trim();
            String price = etPrice.getText().toString().trim();
            String location = etLocation.getText().toString().trim();

            // Validation
            if (TextUtils.isEmpty(name)) {
                etCropName.setError("Crop name is required");
                return;
            }
            if (TextUtils.isEmpty(qty)) {
                etQuantity.setError("Quantity is required");
                return;
            }
            if (TextUtils.isEmpty(price)) {
                etPrice.setError("Price is required");
                return;
            }

            // In real app: save to Firebase here
            // For now, show success message
            Toast.makeText(this,
                    "✅ " + name + " listed successfully!",
                    Toast.LENGTH_LONG).show();

            // Go back to farmer dashboard
            finish();
        });
    }
}