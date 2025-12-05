package com.mooriIt.covoitapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.mooriIt.covoitapp.R;
import com.mooriIt.covoitapp.models.Ride;
import com.mooriIt.covoitapp.models.User;

public class CreateTripActivity extends AppCompatActivity {

    private EditText etDepCity, etDepLat, etDepLon;
    private EditText etArrCity, etArrLat, etArrLon;
    private EditText etDate, etTime, etPrice, etSeats;
    private Button btnCreateTrip, btnViewMap;

    private DatabaseReference mRidesRef;
    private DatabaseReference mUserRef;
    private String uid;
    private String driverName = "Unknown";
    private String driverPhoto = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_trip);

        uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        mRidesRef = FirebaseDatabase.getInstance().getReference("rides");
        mUserRef = FirebaseDatabase.getInstance().getReference("users").child(uid);

        // Load driver info
        mUserRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                User user = snapshot.getValue(User.class);
                if (user != null) {
                    driverName = user.name;
                    driverPhoto = user.photoUrl;
                }
            }
            @Override
            public void onCancelled(DatabaseError error) {}
        });

        etDepCity = findViewById(R.id.etDepCity);
        etDepLat = findViewById(R.id.etDepLat);
        etDepLon = findViewById(R.id.etDepLon);
        etArrCity = findViewById(R.id.etArrCity);
        etArrLat = findViewById(R.id.etArrLat);
        etArrLon = findViewById(R.id.etArrLon);
        etDate = findViewById(R.id.etDate);
        etTime = findViewById(R.id.etTime);
        etPrice = findViewById(R.id.etPrice);
        etSeats = findViewById(R.id.etSeats);
        btnCreateTrip = findViewById(R.id.btnCreateTrip);
        btnViewMap = findViewById(R.id.btnViewMap);

        btnCreateTrip.setOnClickListener(v -> publishTrip());
        btnViewMap.setOnClickListener(v -> startActivity(new Intent(this, MainMapActivity.class)));
    }

    private void publishTrip() {
        String depCity = etDepCity.getText().toString();
        String arrCity = etArrCity.getText().toString();
        String date = etDate.getText().toString();
        String time = etTime.getText().toString();
        String priceStr = etPrice.getText().toString();
        String seatsStr = etSeats.getText().toString();

        if (TextUtils.isEmpty(depCity) || TextUtils.isEmpty(arrCity) || TextUtils.isEmpty(priceStr)) {
            Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double depLat = parseDouble(etDepLat.getText().toString());
        double depLon = parseDouble(etDepLon.getText().toString());
        double arrLat = parseDouble(etArrLat.getText().toString());
        double arrLon = parseDouble(etArrLon.getText().toString());
        double price = Double.parseDouble(priceStr);
        int seats = Integer.parseInt(seatsStr);

        String rideId = mRidesRef.push().getKey();
        Ride ride = new Ride(rideId, uid, depCity, depLat, depLon, arrCity, arrLat, arrLon,
                date, time, price, seats, System.currentTimeMillis(), driverName, driverPhoto);

        if (rideId != null) {
            mRidesRef.child(rideId).setValue(ride).addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    Toast.makeText(CreateTripActivity.this, "Trip published!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(CreateTripActivity.this, "Failed to publish", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    private double parseDouble(String val) {
        try {
            return Double.parseDouble(val);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
