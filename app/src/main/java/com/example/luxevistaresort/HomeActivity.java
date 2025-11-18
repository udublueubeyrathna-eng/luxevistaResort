package com.example.luxevistaresort;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {

    Button btnBookRoom, btnBookService, btnMyBookings, btnHotelInfo, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);


        btnBookRoom = findViewById(R.id.btnBookRoom);
        btnBookService = findViewById(R.id.btnBookService);
        btnMyBookings = findViewById(R.id.btnMyBookings);
        btnHotelInfo = findViewById(R.id.btnHotelInfo);
        btnLogout = findViewById(R.id.btnLogout);


        btnBookRoom.setOnClickListener(v -> startActivity(new Intent(this, RoomBookingActivity.class)));
        btnBookService.setOnClickListener(v -> startActivity(new Intent(this, ServiceBookingActivity.class)));
        btnMyBookings.setOnClickListener(v -> startActivity(new Intent(this, MyBookingsActivity.class)));
        btnHotelInfo.setOnClickListener(v -> startActivity(new Intent(this, HotelInfoActivity.class)));
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });


        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setSelectedItemId(R.id.nav_home); // highlight Home

        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                return true; // Already here
            } else if (itemId == R.id.nav_room) {
                startActivity(new Intent(this, RoomBookingActivity.class));
                return true;
            } else if (itemId == R.id.nav_service) {
                startActivity(new Intent(this, ServiceBookingActivity.class));
                return true;
            } else if (itemId == R.id.nav_bookings) {
                startActivity(new Intent(this, MyBookingsActivity.class));
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }

            return false;
        });
    }
}
