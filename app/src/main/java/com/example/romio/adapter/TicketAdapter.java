package com.example.romio.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.romio.R;
import com.example.romio.model.TicketModel;

import java.util.List;

public class TicketAdapter extends RecyclerView.Adapter<TicketAdapter.TicketViewHolder> {

    private List<TicketModel> ticketList;

    public TicketAdapter(List<TicketModel> ticketList) {
        this.ticketList = ticketList;
    }

    @NonNull
    @Override
    public TicketViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ticket_history, parent, false);
        return new TicketViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TicketViewHolder holder, int position) {
        TicketModel ticket = ticketList.get(position);
        holder.tvPackage.setText("Package: " + ticket.getPackagename());
        holder.tvPrice.setText("Price: ₹" + ticket.getPrice());
        holder.tvTravellers.setText("Travellers: " + ticket.getTravellers());
        holder.tvDate.setText("DOB: " + ticket.getDob());
    }

    @Override
    public int getItemCount() {
        return ticketList.size();
    }

    public static class TicketViewHolder extends RecyclerView.ViewHolder {
        TextView tvPackage, tvPrice, tvTravellers, tvDate;

        public TicketViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPackage = itemView.findViewById(R.id.tvPackage);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvTravellers = itemView.findViewById(R.id.tvTravellers);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}
