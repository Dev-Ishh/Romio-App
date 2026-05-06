package com.example.romio.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.romio.R;
import com.example.romio.adapter.HotelAdapter;
import com.example.romio.model.HotelModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    RecyclerView hotelRecyclerView;
    HotelAdapter hotelAdapter;
    List<HotelModel> hotelList;

    Button btn_suggest;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Initialize views
        btn_suggest = view.findViewById(R.id.btn_suggest); // make sure this ID exists in XML

        hotelRecyclerView = view.findViewById(R.id.hotelRecyclerView);
        hotelRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        // Hotel Data
        hotelList = new ArrayList<>();
        hotelList.add(new HotelModel(R.drawable.hotel7, "Taj Palace", "Mumbai", 4.8));
        hotelList.add(new HotelModel(R.drawable.hotel6, "Leela Palace", "Delhi", 4.7));
        hotelList.add(new HotelModel(R.drawable.hotel5, "Oberoi", "Udaipur", 4.9));
        hotelList.add(new HotelModel(R.drawable.hotel4, "JW Marriott", "Pune", 4.5));

        // Adapter setup
        hotelAdapter = new HotelAdapter(getContext(), hotelList, hotel -> {
            HotelFragment hotelFragment = new HotelFragment();
            getParentFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, hotelFragment)
                    .addToBackStack(null)
                    .commit();
        });

        hotelRecyclerView.setAdapter(hotelAdapter);

        // Q&A logic
        TextView q1 = view.findViewById(R.id.q1);
        TextView a1 = view.findViewById(R.id.a1);
        TextView q2 = view.findViewById(R.id.q2);
        TextView a2 = view.findViewById(R.id.a2);

        q1.setOnClickListener(v -> a1.setVisibility(a1.getVisibility() == View.VISIBLE ? View.GONE : View.VISIBLE));
        q2.setOnClickListener(v -> a2.setVisibility(a2.getVisibility() == View.VISIBLE ? View.GONE : View.VISIBLE));

        // Welcome message logic
        TextView welcomeMessage = view.findViewById(R.id.welcomeMessage);
        FirebaseAuth auth = FirebaseAuth.getInstance();
        String uid = auth.getCurrentUser() != null ? auth.getCurrentUser().getUid() : null;

        if (uid != null) {
            FirebaseFirestore db = FirebaseFirestore.getInstance();
            db.collection("users").document(uid).get().addOnSuccessListener(documentSnapshot -> {
                if (documentSnapshot.exists()) {
                    String userName = documentSnapshot.getString("username");
                    welcomeMessage.setText("Welcome to ROMIO,\n" + userName + "!");
                } else {
                    welcomeMessage.setText("Welcome to ROMIO!");
                }
            }).addOnFailureListener(e -> welcomeMessage.setText("Welcome to ROMIO!"));
        } else {
            welcomeMessage.setText("Welcome to ROMIO!");
        }

        // Suggest button click — navigate to HiddenGemFragment
        btn_suggest.setOnClickListener(view1 -> {
            Hidden_gemFragment hiddenGemFragment = new Hidden_gemFragment();
            getParentFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, hiddenGemFragment)
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }
}
