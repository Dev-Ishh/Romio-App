package com.example.romio.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.romio.R;
import com.example.romio.model.HotelModelPlus;

public class HotelDetailFragment extends Fragment {

    private static final String ARG_HOTEL = "selected_hotel";

    public static HotelDetailFragment newInstance(HotelModelPlus hotel) {
        HotelDetailFragment fragment = new HotelDetailFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_HOTEL, hotel);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_hotel_detail, container, false);

        HotelModelPlus hotel = (HotelModelPlus) getArguments().getSerializable(ARG_HOTEL);

        TextView tvHotelName = view.findViewById(R.id.tv_hotel_name);
        TextView tvLocation = view.findViewById(R.id.tv_location);
        TextView tvPrice = view.findViewById(R.id.tv_price);
        TextView tvDescription = view.findViewById(R.id.tv_description);
        ImageView imageViewHotel = view.findViewById(R.id.image_hotel);
        Button btnBookNow = view.findViewById(R.id.btn_book_now);

        if (hotel != null) {
            tvHotelName.setText(hotel.getName());
            tvLocation.setText(hotel.getLocation());
            tvPrice.setText("₹" + hotel.getPrice());
            tvDescription.setText(hotel.getDescription());
            imageViewHotel.setImageResource(hotel.getImageResourceId());

            btnBookNow.setOnClickListener(v -> {
                HotelConfirmationFragment confirmationFragment = HotelConfirmationFragment.newInstance(hotel);
                FragmentTransaction transaction = requireActivity().getSupportFragmentManager().beginTransaction();
                transaction.replace(R.id.fragment_container, confirmationFragment);
                transaction.addToBackStack(null);
                transaction.commit();
            });
        }

        return view;
    }
}
