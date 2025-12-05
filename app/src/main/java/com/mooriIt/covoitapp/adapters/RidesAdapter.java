package com.mooriIt.covoitapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mooriIt.covoitapp.R;
import com.mooriIt.covoitapp.models.Ride;

import java.util.List;

public class RidesAdapter extends RecyclerView.Adapter<RidesAdapter.RideViewHolder> {

    private List<Ride> rideList;
    private OnRideClickListener listener;

    public interface OnRideClickListener {
        void onReserveClick(Ride ride);
    }

    public RidesAdapter(List<Ride> rideList, OnRideClickListener listener) {
        this.rideList = rideList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RideViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ride, parent, false);
        return new RideViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RideViewHolder holder, int position) {
        Ride ride = rideList.get(position);
        holder.tvRoute.setText(ride.departureCity + " -> " + ride.arrivalCity);
        holder.tvPrice.setText(ride.price + "€");
        holder.tvDateTime.setText(ride.date + " " + ride.time);
        holder.tvDriver.setText("Driver: " + ride.driverName);
        holder.tvSeats.setText(ride.seatsAvailable + " seats left");

        holder.btnReserve.setOnClickListener(v -> listener.onReserveClick(ride));
    }

    @Override
    public int getItemCount() {
        return rideList.size();
    }

    static class RideViewHolder extends RecyclerView.ViewHolder {
        TextView tvRoute, tvPrice, tvDateTime, tvDriver, tvSeats;
        Button btnReserve;

        public RideViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRoute = itemView.findViewById(R.id.tvRoute);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvDateTime = itemView.findViewById(R.id.tvDateTime);
            tvDriver = itemView.findViewById(R.id.tvDriver);
            tvSeats = itemView.findViewById(R.id.tvSeats);
            btnReserve = itemView.findViewById(R.id.btnReserve);
        }
    }
}
