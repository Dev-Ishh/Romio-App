package com.example.romio.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.romio.R;
import com.example.romio.model.HotelModel;

import java.util.List;

public class HotelAdapter extends RecyclerView.Adapter<HotelAdapter.HotelViewHolder> {

    private Context context;
    private List<HotelModel> hotelList;
    private OnHotelClickListener listener;

    // Interface for click callback
    public interface OnHotelClickListener {
        void onHotelClick(HotelModel hotel);
    }

    public HotelAdapter(Context context, List<HotelModel> hotelList, OnHotelClickListener listener) {
        this.context = context;
        this.hotelList = hotelList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public HotelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_hotel_card, parent, false);
        return new HotelViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HotelViewHolder holder, int position) {
        HotelModel hotel = hotelList.get(position);
        holder.imgHotel.setImageResource(hotel.getImageResId());
        holder.tvHotelName.setText(hotel.getName());
        holder.tvHotelLocation.setText(hotel.getLocation());
        holder.tvHotelRating.setText("⭐ " + hotel.getRating());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onHotelClick(hotel);
            }
        });
    }

    @Override
    public int getItemCount() {
        return hotelList.size();
    }

    public static class HotelViewHolder extends RecyclerView.ViewHolder {
        ImageView imgHotel;
        TextView tvHotelName, tvHotelLocation, tvHotelRating;

        public HotelViewHolder(@NonNull View itemView) {
            super(itemView);
            imgHotel = itemView.findViewById(R.id.imgHotel);
            tvHotelName = itemView.findViewById(R.id.tvHotelName);
            tvHotelLocation = itemView.findViewById(R.id.tvHotelLocation);
            tvHotelRating = itemView.findViewById(R.id.tvHotelRating);
        }
    }
}
