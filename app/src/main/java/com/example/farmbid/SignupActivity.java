// com/farmbid/SignupActivity.java
package com.example.farmbid;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {

    private EditText      etName, etPhone, etGst;
    private RadioGroup    rgRole;
    private RadioButton   rbFarmer, rbMerchant;
    private LinearLayout  layoutGst;
    private Button        btnSignup;
    private TextView      tvGoToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        etName      = findViewById(R.id.etSignupName);
        etPhone     = findViewById(R.id.etSignupPhone);
        etGst       = findViewById(R.id.etGst);
        rgRole      = findViewById(R.id.rgRole);
        rbFarmer    = findViewById(R.id.rbFarmer);
        rbMerchant  = findViewById(R.id.rbMerchant);
        layoutGst   = findViewById(R.id.layoutGst);
        btnSignup   = findViewById(R.id.btnSignup);
        tvGoToLogin = findViewById(R.id.tvGoToLogin);

        // Show GST field only when Merchant is selected
        rgRole.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbMerchant) {
                layoutGst.setVisibility(View.VISIBLE);
            } else {
                layoutGst.setVisibility(View.GONE);
                etGst.setText(""); // clear if switching back
            }
        });

        btnSignup.setOnClickListener(v -> handleSignup());

        tvGoToLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }

    private void handleSignup() {
        String name  = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        int    selectedRole = rgRole.getCheckedRadioButtonId();

        // ── Validate Name ─────────────────────────────────
        if (TextUtils.isEmpty(name)) {
            etName.setError("Name is required");
            etName.requestFocus();
            return;
        }
        if (name.length() < 2) {
            etName.setError("Enter a valid name");
            etName.requestFocus();
            return;
        }

        // ── Validate Phone ────────────────────────────────
        if (TextUtils.isEmpty(phone)) {
            etPhone.setError("Phone number is required");
            etPhone.requestFocus();
            return;
        }
        if (phone.length() != 10 || !phone.matches("[6-9][0-9]{9}")) {
            etPhone.setError("Enter a valid 10-digit Indian phone number");
            etPhone.requestFocus();
            return;
        }

        // ── Check if already registered ───────────────────
        if (DataStore.getInstance().isPhoneRegistered(phone)) {
            etPhone.setError("This phone number is already registered");
            etPhone.requestFocus();
            return;
        }

        // ── Validate Role ─────────────────────────────────
        if (selectedRole == -1) {
            Toast.makeText(this, "Please select your role", Toast.LENGTH_SHORT).show();
            return;
        }

        String role = (selectedRole == R.id.rbMerchant) ? "MERCHANT" : "FARMER";
        String gst  = "";

        // ── Validate GST (merchants only) ─────────────────
        if (role.equals("MERCHANT")) {
            gst = etGst.getText().toString().trim();
            if (TextUtils.isEmpty(gst)) {
                etGst.setError("GST number is required for merchants");
                etGst.requestFocus();
                return;
            }
            if (gst.length() != 15) {
                etGst.setError("GST must be exactly 15 characters");
                etGst.requestFocus();
                return;
            }
        }

        // ── All validations passed: save user ─────────────
        User newUser = new User(name, phone, role, gst);
        DataStore.getInstance().addUser(newUser);

        Toast.makeText(this,
                "Account created! Please login.", Toast.LENGTH_LONG).show();

        // Go back to Login
        Intent intent = new Intent(this, LoginActivity.class);
        intent.putExtra("registered_phone", phone); // pre-fill phone in login
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }
}