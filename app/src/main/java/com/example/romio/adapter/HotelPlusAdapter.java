package com.example.romio.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.romio.R;
import com.example.romio.model.HotelModelPlus;

import java.util.List;

public class HotelPlusAdapter extends RecyclerView.Adapter<HotelPlusAdapter.ViewHolder> {

    public interface OnHotelClickListener {
        void onHotelClick(HotelModelPlus hotel);
    }

    private Context context;
    private List<HotelModelPlus> hotelList;
    private OnHotelClickListener listener;

    public HotelPlusAdapter(Context context, List<HotelModelPlus> hotelList, OnHotelClickListener listener) {
        this.context = context;
        this.hotelList = hotelList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_hotel_plus, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HotelModelPlus hotel = hotelList.get(position);
        holder.tvHotelName.setText(hotel.getName());
        holder.tvLocation.setText(hotel.getLocation());
        holder.tvPrice.setText("₹" + hotel.getPrice());
        holder.imageViewHotel.setImageResource(hotel.getImageResourceId());

        // Open details when 'Book' button is clicked
        holder.btnBook.setOnClickListener(v -> listener.onHotelClick(hotel));
    }

    @Override
    public int getItemCount() {
        return hotelList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvHotelName, tvLocation, tvPrice;
        ImageView imageViewHotel;
        Button btnBook;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHotelName = itemView.findViewById(R.id.hotel_name);
            tvLocation = itemView.findViewById(R.id.hotel_location);
            tvPrice = itemView.findViewById(R.id.hotel_price);
            imageViewHotel = itemView.findViewById(R.id.hotel_image);
            btnBook = itemView.findViewById(R.id.btn_book); // Make sure this ID exists in item_hotel_plus.xml
        }
    }
}
