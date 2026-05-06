package com.example.romio;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class TicketActivity extends AppCompatActivity {

    TextView tvUserDetails;
    Button btnSendEmail, btnhomepage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ticket);

        Toast.makeText(this, "TicketActivity Started", Toast.LENGTH_SHORT).show();

        // Initialize views
        tvUserDetails = findViewById(R.id.tvUserDetails);
        btnSendEmail = findViewById(R.id.btnSendEmail);
        btnhomepage = findViewById(R.id.btnhomepage);

        // Get data from intent
        String name = getIntent().getStringExtra("username");
        String email = getIntent().getStringExtra("email");
        String mobile = getIntent().getStringExtra("mobile");
        String dob = getIntent().getStringExtra("dob");
        String gender = getIntent().getStringExtra("gender");
        String emergency = getIntent().getStringExtra("emergency");
        String upi = getIntent().getStringExtra("upi");
        String travellers = getIntent().getStringExtra("travellers");
        String idProof = getIntent().getStringExtra("idproof");
        String comments = getIntent().getStringExtra("comments");
        String packageName = getIntent().getStringExtra("package_name");
        String price = getIntent().getStringExtra("package_price");

        // Format the ticket
        String ticket = "🎫 Ticket Details:\n\n" +
                "Name: " + name +
                "\nEmail: " + email +
                "\nMobile: " + mobile +
                "\nDOB: " + dob +
                "\nGender: " + gender +
                "\nEmergency Contact: " + emergency +
                "\nUPI ID: " + upi +
                "\nTravellers: " + travellers +
                "\nID Proof: " + idProof +
                "\nComments: " + comments +
                "\n\nPackage: " + packageName +
                "\nTotal Price: " + price;

        // Display ticket
        tvUserDetails.setText(ticket);

        // Save ticket to Firestore
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser != null) {
            String uid = currentUser.getUid();
            FirebaseFirestore db = FirebaseFirestore.getInstance();

            Map<String, Object> ticketMap = new HashMap<>();
            ticketMap.put("name", name);
            ticketMap.put("email", email);
            ticketMap.put("mobile", mobile);
            ticketMap.put("dob", dob);
            ticketMap.put("gender", gender);
            ticketMap.put("emergency", emergency);
            ticketMap.put("upi", upi);
            ticketMap.put("travellers", travellers);
            ticketMap.put("idproof", idProof);
            ticketMap.put("comments", comments);
            ticketMap.put("package", packageName);
            ticketMap.put("price", price);

            db.collection("users")
                    .document(uid)
                    .collection("tickets")
                    .add(ticketMap)
                    .addOnSuccessListener(documentReference ->
                            Toast.makeText(this, "Ticket saved to Firestore!", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(this, "Failed to save ticket: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        }

        // Send email
        btnSendEmail.setOnClickListener(v -> {
            Intent emailIntent = new Intent(Intent.ACTION_SEND);
            emailIntent.setType("message/rfc822");
            emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Your Tour Ticket: " + packageName);
            emailIntent.putExtra(Intent.EXTRA_TEXT, ticket);

            try {
                startActivity(Intent.createChooser(emailIntent, "Send ticket via email..."));
            } catch (android.content.ActivityNotFoundException ex) {
                Toast.makeText(TicketActivity.this, "No email client is installed on your device.", Toast.LENGTH_SHORT).show();
            }
        });

        // Go back to homepage
        btnhomepage.setOnClickListener(view -> {
            startActivity(new Intent(TicketActivity.this, MainActivity.class));
            finish();
        });
    }
}
