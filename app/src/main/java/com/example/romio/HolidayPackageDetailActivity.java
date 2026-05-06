package com.example.romio;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class HolidayPackageDetailActivity extends AppCompatActivity {

    TextView tvDetailTitle, tvDetailLocation, tvDetailDuration, tvDetailPrice;
    TextView tvDetailStay, tvDetailMeal, tvDetailTransport, tvTourSpots, tvTravelDates;
    Button btnBookTrip;
    ImageView imgDetailPackage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_holiday_package_detail);

        // Initialize views
        tvDetailTitle = findViewById(R.id.tvDetailTitle);
        tvDetailLocation = findViewById(R.id.tvDetailLocation);
        tvDetailDuration = findViewById(R.id.tvDetailDuration);
        tvDetailPrice = findViewById(R.id.tvDetailPrice);
        imgDetailPackage = findViewById(R.id.img);
        tvDetailStay = findViewById(R.id.tvDetailStay);
        tvDetailMeal = findViewById(R.id.tvDetailMeal);
        tvDetailTransport = findViewById(R.id.tvDetailTransport);
        tvTourSpots = findViewById(R.id.tvTourSpots);
        tvTravelDates = findViewById(R.id.tvTravelDates);
        btnBookTrip = findViewById(R.id.btnBookTrip);

        // Receive data from previous activity
        String title = getIntent().getStringExtra("title");
        String location = getIntent().getStringExtra("location");
        String duration = getIntent().getStringExtra("duration");
        String price = getIntent().getStringExtra("price");
        int imageResId = getIntent().getIntExtra("imageResId", R.drawable.intro4);
        String keyHighlights = getIntent().getStringExtra("keyHighlights");
        String tourSpots = getIntent().getStringExtra("tourSpots");
        String travelDates = getIntent().getStringExtra("travelDates");

        // Set data to views
        tvDetailTitle.setText("Holiday Package: " + title);
        tvDetailLocation.setText(location);
        tvDetailDuration.setText(duration);
        tvDetailPrice.setText(price);
        imgDetailPackage.setImageResource(imageResId);
        tvDetailStay.setText(keyHighlights);
        tvTourSpots.setText(tourSpots);
        tvTravelDates.setText(travelDates);

        // Send selected package title to next screen
        btnBookTrip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(HolidayPackageDetailActivity.this, ConfirmHolidayPackageActivity.class);
                i.putExtra("selected_package_name", title); // ✅ Sending package name
                startActivity(i);
            }
        });
    }
}
