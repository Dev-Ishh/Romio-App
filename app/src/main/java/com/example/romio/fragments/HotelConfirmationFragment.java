package com.example.romio.fragments;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.romio.HotelBookingDoneDialog;
import com.example.romio.R;
import com.example.romio.model.HotelModelPlus;

import java.util.Calendar;

public class HotelConfirmationFragment extends Fragment {

    private static final String ARG_HOTEL = "selected_hotel";

    public static HotelConfirmationFragment newInstance(HotelModelPlus hotel) {
        HotelConfirmationFragment fragment = new HotelConfirmationFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_HOTEL, hotel);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_hotel_confirmation, container, false);

        HotelModelPlus hotel = (HotelModelPlus) getArguments().getSerializable(ARG_HOTEL);

        TextView tvHotelName = view.findViewById(R.id.tv_hotel_name);
        TextView tvLocation = view.findViewById(R.id.tv_location);
        TextView tvPrice = view.findViewById(R.id.tv_price);
        TextView tvTotalPrice = view.findViewById(R.id.tv_total_price);
        ImageView imageHotel = view.findViewById(R.id.image_hotel);
        EditText etCheckIn = view.findViewById(R.id.et_check_in);
        EditText etCheckOut = view.findViewById(R.id.et_check_out);
        EditText etNumberOfPeople = view.findViewById(R.id.et_number_of_people);
        Button btnConfirm = view.findViewById(R.id.btn_confirm_booking);

        if (hotel != null) {
            tvHotelName.setText(hotel.getName());
            tvLocation.setText(hotel.getLocation());
            tvPrice.setText("₹" + hotel.getPrice() + " / night");
            imageHotel.setImageResource(hotel.getImageResourceId());

            int totalPrice = hotel.getPrice() * hotel.getTotalNights();
            tvTotalPrice.setText("₹" + totalPrice);
        }

        // Set up date picker for Check-In and Check-Out
        etCheckIn.setOnClickListener(v -> showDatePickerDialog(etCheckIn));
        etCheckOut.setOnClickListener(v -> showDatePickerDialog(etCheckOut));

        btnConfirm.setOnClickListener(v -> {
            String checkIn = etCheckIn.getText().toString();
            String checkOut = etCheckOut.getText().toString();
            String people = etNumberOfPeople.getText().toString();

            // Show Booking Done Dialog
            HotelBookingDoneDialog dialog = new HotelBookingDoneDialog();
            dialog.show(getParentFragmentManager(), "HotelBookingDoneDialog");
        });

        return view;
    }

    private void showDatePickerDialog(EditText editText) {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(getActivity(), (view, year1, month1, dayOfMonth) -> {
            // Format the selected date as you prefer
            String selectedDate = dayOfMonth + "/" + (month1 + 1) + "/" + year1;
            editText.setText(selectedDate); // Set the selected date to the EditText
        }, year, month, day);

        datePickerDialog.show();
    }
}
