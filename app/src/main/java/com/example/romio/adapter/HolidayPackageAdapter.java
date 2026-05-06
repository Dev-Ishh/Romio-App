package com.example.romio.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.romio.R;
import com.example.romio.model.HolidayPackageModel;
import com.example.romio.HolidayPackageDetailActivity;

import java.util.List;

public class HolidayPackageAdapter extends RecyclerView.Adapter<HolidayPackageAdapter.HolidayPackageViewHolder> {

    private Context context;
    private List<HolidayPackageModel> packageList;

    public HolidayPackageAdapter(Context context, List<HolidayPackageModel> packageList) {
        this.context = context;
        this.packageList = packageList;
    }

    @NonNull
    @Override
    public HolidayPackageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_holiday_packages, parent, false);
        return new HolidayPackageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HolidayPackageViewHolder holder, int position) {
        HolidayPackageModel model = packageList.get(position);

        holder.tvTitle.setText(model.getTitle());
        holder.tvLocation.setText("Location: " + model.getLocation());
        holder.tvDuration.setText("Duration: " + model.getDuration());
        holder.tvPrice.setText("Price: " + model.getPrice());
        holder.img.setImageResource(model.getImageResId());

        // When the button is clicked
        holder.btnNext.setOnClickListener(v -> {
            Intent intent = new Intent(context, HolidayPackageDetailActivity.class);
            intent.putExtra("title", model.getTitle());
            intent.putExtra("location", model.getLocation());
            intent.putExtra("duration", model.getDuration());
            intent.putExtra("price", model.getPrice());
            intent.putExtra("imageResId", model.getImageResId());
            intent.putExtra("keyHighlights", model.getKeyHighlights());
            intent.putExtra("tourSpots", model.getTourSpots());
            intent.putExtra("travelDates", model.getTravelDates());
            context.startActivity(intent);
        });

        // ✅ When the entire card/item is clicked
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, HolidayPackageDetailActivity.class);
            intent.putExtra("title", model.getTitle());
            intent.putExtra("location", model.getLocation());
            intent.putExtra("duration", model.getDuration());
            intent.putExtra("price", model.getPrice());
            intent.putExtra("imageResId", model.getImageResId());
            context.startActivity(intent);
        });
    }



    @Override
    public int getItemCount() {
        return packageList.size();
    }

    public static class HolidayPackageViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvLocation, tvDuration, tvPrice;
        ImageView img;
        ImageButton btnNext;

        public HolidayPackageViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvPackageTitle);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvDuration = itemView.findViewById(R.id.tvDuration);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            img = itemView.findViewById(R.id.imgPackage);
            btnNext = itemView.findViewById(R.id.btnNext);
        }
    }
}
