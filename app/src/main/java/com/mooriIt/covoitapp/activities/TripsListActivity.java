package com.mooriIt.covoitapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.mooriIt.covoitapp.R;
import com.mooriIt.covoitapp.adapters.RidesAdapter;
import com.mooriIt.covoitapp.models.Reservation;
import com.mooriIt.covoitapp.models.Ride;

import java.util.ArrayList;
import java.util.List;

public class TripsListActivity extends AppCompatActivity {

    private RecyclerView rvTrips;
    private RidesAdapter adapter;
    private List<Ride> rideList;
    private DatabaseReference mRidesRef;
    private Button btnMyReservations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trips_list);

        mRidesRef = FirebaseDatabase.getInstance().getReference("rides");
        rvTrips = findViewById(R.id.rvTrips);
        btnMyReservations = findViewById(R.id.btnMyReservations);

        rvTrips.setLayoutManager(new LinearLayoutManager(this));
        rideList = new ArrayList<>();
        adapter = new RidesAdapter(rideList, this::reserveRide);
        rvTrips.setAdapter(adapter);

        loadRides();

        btnMyReservations.setOnClickListener(v -> startActivity(new Intent(this, MyReservationsActivity.class)));
    }

    private void loadRides() {
        mRidesRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                rideList.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    Ride ride = data.getValue(Ride.class);
                    if (ride != null && ride.seatsAvailable > 0) {
                        rideList.add(ride);
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(TripsListActivity.this, "Failed to load rides", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void reserveRide(Ride ride) {
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        DatabaseReference resRef = FirebaseDatabase.getInstance().getReference("reservations");
        String resId = resRef.push().getKey();

        Reservation reservation = new Reservation(resId, ride.rideId, uid, "pending", System.currentTimeMillis());
        resRef.child(resId).setValue(reservation).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                // Decrement seats
                mRidesRef.child(ride.rideId).child("seatsAvailable").setValue(ride.seatsAvailable - 1);
                Toast.makeText(TripsListActivity.this, "Reservation sent!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(TripsListActivity.this, "Failed to reserve", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
