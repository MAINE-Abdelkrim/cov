package com.mooriIt.covoitapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.mooriIt.covoitapp.R;

public class RoleSelectionActivity extends AppCompatActivity {

    private Button btnDriver, btnPassenger;
    private DatabaseReference mDatabase;
    private String uid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        if (FirebaseAuth.getInstance().getCurrentUser() == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
        uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        mDatabase = FirebaseDatabase.getInstance().getReference("users").child(uid);

        btnDriver = findViewById(R.id.btnDriver);
        btnPassenger = findViewById(R.id.btnPassenger);

        btnDriver.setOnClickListener(v -> setRole("driver"));
        btnPassenger.setOnClickListener(v -> setRole("passenger"));
    }

    private void setRole(String role) {
        mDatabase.child("role").setValue(role).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                if ("driver".equals(role)) {
                    startActivity(new Intent(RoleSelectionActivity.this, CreateTripActivity.class));
                } else {
                    startActivity(new Intent(RoleSelectionActivity.this, TripsListActivity.class));
                }
                finish();
            } else {
                Toast.makeText(RoleSelectionActivity.this, "Failed to update role", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
