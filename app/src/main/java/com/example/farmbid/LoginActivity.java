// com/farmbid/LoginActivity.java
package com.example.farmbid;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etPhone;
    private Button   btnSendOtp;
    private TextView tvGoToSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etPhone     = findViewById(R.id.etPhoneNumber);
        btnSendOtp  = findViewById(R.id.btnSendOtp);
        tvGoToSignup = findViewById(R.id.tvGoToSignup); // add this to XML

        // Pre-fill phone if coming back from SignupActivity
        String registeredPhone = getIntent().getStringExtra("registered_phone");
        if (registeredPhone != null) {
            etPhone.setText(registeredPhone);
        }

        btnSendOtp.setOnClickListener(v -> {
            String phone = etPhone.getText().toString().trim();

            if (TextUtils.isEmpty(phone) || phone.length() != 10) {
                etPhone.setError("Enter a valid 10-digit phone number");
                return;
            }

            // Check if user is registered before sending OTP
            if (!DataStore.getInstance().isPhoneRegistered(phone)) {
                Toast.makeText(this,
                        "Phone not registered. Please Sign Up first.",
                        Toast.LENGTH_LONG).show();
                return;
            }

            // Navigate to OTP screen
            Intent intent = new Intent(this, OtpActivity.class);
            intent.putExtra("phone", phone);
            startActivity(intent);
        });

        // Navigate to Signup
        tvGoToSignup.setOnClickListener(v -> {
            startActivity(new Intent(this, SignupActivity.class));
        });
    }
}