package com.example.romio.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.romio.R;
import com.example.romio.model.TicketModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.*;

import java.util.ArrayList;
import java.util.List;

public class ProfileFragment extends Fragment {

    private DatabaseReference dbRef;
    private List<TicketModel> ticketList = new ArrayList<>();
    private Button btnTicketHistory;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        btnTicketHistory = view.findViewById(R.id.btnTicketHistory);

        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();

        if (currentUser != null) {
            String uid = currentUser.getUid();

            dbRef = FirebaseDatabase.getInstance()
                    .getReference("Users")
                    .child(uid)
                    .child("tickets");

            dbRef.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    ticketList.clear();
                    for (DataSnapshot ticketSnap : snapshot.getChildren()) {
                        TicketModel ticket = ticketSnap.getValue(TicketModel.class);
                        if (ticket != null) {
                            ticketList.add(ticket);
                        }
                    }
                    Toast.makeText(getContext(), "Fetched " + ticketList.size() + " tickets", Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Toast.makeText(getContext(), "Failed to load history: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });

        } else {
            Toast.makeText(getContext(), "User not signed in", Toast.LENGTH_SHORT).show();
        }

        btnTicketHistory.setOnClickListener(v -> {
            requireActivity()
                    .getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new TicketHistoryFragment())
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }
}
