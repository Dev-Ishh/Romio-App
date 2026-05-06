package com.example.romio.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.romio.R;
import com.example.romio.adapter.HolidayPackageAdapter;
import com.example.romio.model.HolidayPackageModel;

import java.util.ArrayList;
import java.util.List;

public class HolidayPackageFragment extends Fragment {

    RecyclerView recyclerView;
    List<HolidayPackageModel> packageList;
    HolidayPackageAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_holidays, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewPackages);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Fill full data now
        packageList = new ArrayList<>();
        packageList.add(new HolidayPackageModel(
                "Beach Bliss",
                "Goa",
                "3 Days",
                "₹9999",
                R.drawable.intro_img,
                "2 Nights stay, Beachside dinner, Water sports",
                "Calangute Beach, Fort Aguada, Baga Beach",
                "12 May 2025 - 15 May 2025"
        ));

        packageList.add(new HolidayPackageModel(
                "Mountain Escape",
                "Manali",
                "5 Days",
                "₹14999",
                R.drawable.intro4,
                "Himalayan views, Snow activities, Local cuisine",
                "Solang Valley, Hadimba Temple, Mall Road",
                "20 May 2025 - 25 May 2025"
        ));

        adapter = new HolidayPackageAdapter(getContext(), packageList);
        recyclerView.setAdapter(adapter);

        return view;
    }
}
