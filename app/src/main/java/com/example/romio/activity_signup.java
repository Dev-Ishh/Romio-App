package com.example.romio;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;

import com.example.romio.model.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import es.dmoral.toasty.Toasty;

public class activity_signup extends AppCompatActivity {

    private FirebaseAuth auth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        TextView tv_signin = findViewById(R.id.tv_signin);
        EditText et_nm = findViewById(R.id.et_nm);
        EditText et_em = findViewById(R.id.et_em);
        EditText et_pass = findViewById(R.id.et_pass);
        TextView btn_su = findViewById(R.id.btn_su);

        getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        );

        // Set status bar color and appearance
        getWindow().setStatusBarColor(Color.WHITE);
        WindowInsetsControllerCompat insetsController = new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        insetsController.setAppearanceLightStatusBars(true);

        // Set "Sign-in" text color to blue
        SpannableString spannableString = new SpannableString("Already have an account? Sign-in");
        int startIndex = spannableString.toString().indexOf("Sign-in");
        int endIndex = startIndex + "Sign-in".length();
        //spannableString.setSpan(new ForegroundColorSpan(Color.BLUE), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FFA500")), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

        tv_signin.setText(spannableString);
        tv_signin.setOnClickListener(v -> startActivity(new Intent(activity_signup.this, activity_signin.class)));

        btn_su.setOnClickListener(v -> {
            String username = et_nm.getText().toString().trim();
            String email = et_em.getText().toString().trim();
            String password = et_pass.getText().toString().trim();

            if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toasty.warning(activity_signup.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            createUser(email, password, username);
        });
    }

    private void createUser(String email, String password, String username) {
        auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser firebaseUser = auth.getCurrentUser();
                        if (firebaseUser != null) {
                            String userId = firebaseUser.getUid();
                            saveUserToFirestore(userId, username, email);
                        }
                    } else {
                        Toasty.error(activity_signup.this, "Sign-up Failed: " + Objects.requireNonNull(task.getException()).getMessage(), Toast.LENGTH_SHORT).show();
                        Log.e("SIGNUP_ERROR", Objects.requireNonNull(task.getException()).getMessage());
                    }
                });
    }

    private void saveUserToFirestore(String userId, String username, String email) {
        User user = new User(userId, username, email);

        db.collection("users").document(userId)
                .set(user)
                .addOnSuccessListener(aVoid -> {
                    Toasty.success(activity_signup.this, "Account Created Successfully!", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(activity_signup.this, MainActivity.class));
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(activity_signup.this, "Error saving user: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    Log.e("FIRESTORE_ERROR", Objects.requireNonNull(e.getMessage()));
                });
    }
}
