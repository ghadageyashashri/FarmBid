// com/farmbid/OtpActivity.java
package com.example.farmbid;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class OtpActivity extends AppCompatActivity {

    private static final String DUMMY_OTP = "123456";

    private EditText etOtp;
    private Button   btnVerify;
    private String   phone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp);

        phone     = getIntent().getStringExtra("phone");
        etOtp     = findViewById(R.id.etOtp);
        btnVerify = findViewById(R.id.btnVerifyOtp);

        btnVerify.setOnClickListener(v -> {
            String otp = etOtp.getText().toString().trim();

            if (TextUtils.isEmpty(otp) || otp.length() != 6) {
                etOtp.setError("Enter 6-digit OTP");
                return;
            }

            if (!otp.equals(DUMMY_OTP)) {
                etOtp.setError("Incorrect OTP. Use 123456 for testing.");
                return;
            }

            // ── OTP verified: set current user session ────
            User user = DataStore.getInstance().getUserByPhone(phone);
            if (user != null) {
                DataStore.getInstance().setCurrentUser(user);

                // Skip role selection — user already has a role
                String role = user.getRole();
                Intent intent;
                if (role.equals("FARMER")) {
                    intent = new Intent(this, FarmerDashboardActivity.class);
                } else {
                    intent = new Intent(this, MerchantDashboardActivity.class);
                }
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "User not found. Please signup.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}