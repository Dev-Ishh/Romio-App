package com.example.romio.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.romio.R;
import com.example.romio.adapter.HotelPlusAdapter;
import com.example.romio.model.HotelModelPlus;

import java.util.ArrayList;

public class HotelFragment extends Fragment {

    private ArrayList<HotelModelPlus> hotelList;
    private RecyclerView recyclerView;
    private HotelPlusAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_hotel, container, false);

        recyclerView = view.findViewById(R.id.recycler_hotels);
        hotelList = new ArrayList<>();

        hotelList.add(new HotelModelPlus(
                "Taj Palace",
                "Mumbai",
                5499,
                4.8f,
                "Located in the heart of Mumbai, Taj Palace offers luxurious rooms with stunning views of the Arabian Sea. Known for its royal heritage, 24/7 butler service, fine dining restaurants, spa, and grand architecture, it’s perfect for luxury travelers seeking an elite experience.",
                R.drawable.hotel7
        ));

        hotelList.add(new HotelModelPlus(
                "Leela Palace",
                "Delhi",
                4999,
                4.7f,
                "The Leela Palace New Delhi is a perfect blend of Lutyen’s architecture and Indian grandeur. With elegantly furnished rooms, fine dining restaurants, and a rooftop infinity pool overlooking the city, it offers a majestic stay for business and leisure travelers alike.",
                R.drawable.hotel6
        ));

        hotelList.add(new HotelModelPlus(
                "Oberoi Udaivilas",
                "Udaipur",
                5999,
                4.9f,
                "Set beside Lake Pichola, Oberoi Udaivilas is a destination in itself with Mughal-inspired architecture, luxury boat rides, spa therapy, and candlelit lakeside dinners. Ideal for couples and luxury travelers wanting a serene and royal experience.",
                R.drawable.hotel5
        ));

        hotelList.add(new HotelModelPlus(
                "JW Marriott",
                "Pune",
                3999,
                4.5f,
                "JW Marriott Pune combines contemporary design with warm hospitality. Features include rooftop bars, world-class restaurants, wellness spa, and proximity to major IT hubs, making it perfect for business professionals and urban explorers.",
                R.drawable.hotel4
        ));

        hotelList.add(new HotelModelPlus(
                "Hotel Royal Palace",
                "Mumbai",
                2999,
                4.5f,
                "Experience luxury at its finest at Hotel Royal Palace, located in the heart of Mumbai. This elegant sea-facing hotel offers spacious rooms with modern amenities, an infinity pool, 24-hour room service, and easy access to iconic attractions like Marine Drive and Gateway of India. Perfect for both business and leisure travelers.",
                R.drawable.hotel1
        ));

        hotelList.add(new HotelModelPlus(
                "Snow Valley Inn",
                "Manali",
                1899,
                4.3f,
                "Nestled in the snow-capped mountains of Manali, Snow Valley Inn offers a cozy, peaceful stay with breathtaking views of the Himalayas. Guests can enjoy warm hospitality, heated rooms, a multi-cuisine restaurant, and activities like skiing, trekking, and bonfire nights. Ideal for nature lovers and adventure seekers.",
                R.drawable.hotel2
        ));



        adapter = new HotelPlusAdapter(getActivity(), hotelList, this::openHotelDetails);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        return view;
    }

    private void openHotelDetails(HotelModelPlus hotel) {
        HotelDetailFragment detailFragment = HotelDetailFragment.newInstance(hotel);
        getParentFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, detailFragment)
                .addToBackStack(null)
                .commit();
    }
}
