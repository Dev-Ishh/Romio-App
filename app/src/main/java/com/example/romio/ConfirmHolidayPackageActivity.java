package com.example.romio;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.text.TextWatcher;
import android.text.Editable;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmHolidayPackageActivity extends AppCompatActivity {

    private EditText etUsername, etEmail, etMobile, etTravellers, etDob, etGender, etEmergency, etUpi, etIdProof, etComments;
    private TextView tvTotalAmount;
    private Button btnSubmit;

    private int pricePerPerson = 15000; // Per person cost

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirm_holiday_package);

        // Initialize all EditTexts
        etUsername = findViewById(R.id.et_username);
        etEmail = findViewById(R.id.et_email);
        etMobile = findViewById(R.id.et_mobile);
        etTravellers = findViewById(R.id.et_travellers);
        etDob = findViewById(R.id.et_dob);
        etGender = findViewById(R.id.et_gender);
        etEmergency = findViewById(R.id.et_emergency);
        etUpi = findViewById(R.id.et_upi);
        etIdProof = findViewById(R.id.et_idproof);
        etComments = findViewById(R.id.et_comments);

        tvTotalAmount = findViewById(R.id.tv_total_amount);
        btnSubmit = findViewById(R.id.btnSubmit);

        etTravellers.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                updateTotalAmount();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        btnSubmit.setOnClickListener(v -> {
            if (validateFields()) {
                showSuccessDialog();
            }
        });
    }

    private boolean validateFields() {
        String username = etUsername.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String mobile = etMobile.getText().toString().trim();
        String dob = etDob.getText().toString().trim();
        String gender = etGender.getText().toString().trim();
        String emergency = etEmergency.getText().toString().trim();
        String upi = etUpi.getText().toString().trim();
        String travellers = etTravellers.getText().toString().trim();
        String idProof = etIdProof.getText().toString().trim();

        if (username.isEmpty()) {
            etUsername.setError("Username is required");
            return false;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email");
            return false;
        }

        if (!mobile.matches("[6-9][0-9]{9}")) {
            etMobile.setError("Enter a valid 10-digit mobile number");
            return false;
        }

        if (dob.isEmpty()) {
            etDob.setError("Date of Birth is required");
            return false;
        }

        if (gender.isEmpty() || (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female") && !gender.equalsIgnoreCase("Other"))) {
            etGender.setError("Enter Male, Female, or Other");
            return false;
        }

        if (!emergency.matches("[6-9][0-9]{9}")) {
            etEmergency.setError("Enter valid emergency contact");
            return false;
        }

        if (!upi.matches("[\\w.-]+@[\\w]+")) {
            etUpi.setError("Enter valid UPI ID (e.g. name@bank)");
            return false;
        }

        if (travellers.isEmpty() || Integer.parseInt(travellers) <= 0) {
            etTravellers.setError("Enter number greater than 0");
            return false;
        }

        if (idProof.isEmpty()) {
            etIdProof.setError("Enter ID proof type");
            return false;
        }

        return true;
    }

    private void updateTotalAmount() {
        String travellersStr = etTravellers.getText().toString().trim();
        if (!travellersStr.isEmpty()) {
            try {
                int travellers = Integer.parseInt(travellersStr);
                int total = travellers * pricePerPerson;
                tvTotalAmount.setText("Total Amount: ₹" + total);
            } catch (NumberFormatException e) {
                tvTotalAmount.setText("Total Amount: ₹0");
            }
        } else {
            tvTotalAmount.setText("Total Amount: ₹0");
        }
    }

    private void showSuccessDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_payment_success, null);
        builder.setView(view);

        AlertDialog dialog = builder.create();
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.show();

        Button btnGenerate = view.findViewById(R.id.btnGenerateTicket);
        if (btnGenerate == null) {
            Toast.makeText(this, "btnGenerateTicket not found!", Toast.LENGTH_SHORT).show();
            return;
        }

        btnGenerate.setOnClickListener(v1 -> {
            dialog.dismiss();

            // Debugging toast
            Toast.makeText(this, "Generating Ticket...", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(ConfirmHolidayPackageActivity.this, TicketActivity.class);
            intent.putExtra("username", etUsername.getText().toString());
            intent.putExtra("email", etEmail.getText().toString());
            intent.putExtra("mobile", etMobile.getText().toString());
            intent.putExtra("dob", etDob.getText().toString());
            intent.putExtra("gender", etGender.getText().toString());
            intent.putExtra("emergency", etEmergency.getText().toString());
            intent.putExtra("upi", etUpi.getText().toString());
            intent.putExtra("travellers", etTravellers.getText().toString());
            intent.putExtra("idproof", etIdProof.getText().toString());
            intent.putExtra("comments", etComments.getText().toString());

            String packageName = getIntent().getStringExtra("selected_package_name");
            if (packageName != null) {
                intent.putExtra("package_name", packageName);
            }

            try {
                int totalPrice = Integer.parseInt(etTravellers.getText().toString()) * pricePerPerson;
                intent.putExtra("package_price", "₹" + totalPrice);
            } catch (NumberFormatException e) {
                intent.putExtra("package_price", "₹0");
            }

            startActivity(intent);
        });
    }
}
