package com.example.romio;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.Objects;

import es.dmoral.toasty.Toasty;

public class activity_signin extends AppCompatActivity {

    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signin);

        auth = FirebaseAuth.getInstance();  // Initialize Firebase Auth

        getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        );

        TextView tv_signup = findViewById(R.id.tv_signin);
        EditText et_em = findViewById(R.id.et_em);
        EditText et_pass = findViewById(R.id.et_pass);
        TextView btn_login = findViewById(R.id.btn_su);

        // Set the status bar color to white
        getWindow().setStatusBarColor(Color.WHITE);

        // Ensure status bar icons remain visible on light background
        WindowInsetsControllerCompat insetsController = new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        insetsController.setAppearanceLightStatusBars(true);

        // Set "Sign-up" text color to blue
        SpannableString spannableString = new SpannableString("Don't have an account? Sign-up");
        int startIndex = spannableString.toString().indexOf("Sign-up");
        int endIndex = startIndex + "Sign-up".length();
        //spannableString.setSpan(new ForegroundColorSpan(Color.BLUE), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FFA500")), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

        tv_signup.setText(spannableString);
        tv_signup.setOnClickListener(v -> {
            Intent i = new Intent(activity_signin.this, activity_signup.class);
            startActivity(i);
        });

        // Handle login button click
        btn_login.setOnClickListener(v -> {
            String email = et_em.getText().toString().trim();
            String password = et_pass.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toasty.warning(activity_signin.this, "Please enter email and password", Toast.LENGTH_SHORT).show();
                return;
            }

            loginUser(email, password);
        });
    }

    private void loginUser(String email, String password) {
        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser user = auth.getCurrentUser();
                        if (user != null) {
                            Toasty.success(activity_signin.this, "Login Successful!", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(activity_signin.this, MainActivity.class);
                            startActivity(intent);
                            finish(); // Close login activity
                        }
                    } else {
                        Toasty.error(activity_signin.this, "Login Failed: " + Objects.requireNonNull(task.getException()).getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
