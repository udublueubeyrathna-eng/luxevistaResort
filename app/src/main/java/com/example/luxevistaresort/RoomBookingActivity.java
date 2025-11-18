package com.example.luxevistaresort;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RoomBookingActivity extends AppCompatActivity {

    Button bookRoom1Btn, bookRoom2Btn;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_booking);

        db = new DatabaseHelper(this);

        bookRoom1Btn = findViewById(R.id.bookRoom1Btn);
        bookRoom2Btn = findViewById(R.id.bookRoom2Btn);

        bookRoom1Btn.setOnClickListener(v -> {
            boolean booked = db.bookRoom("Ocean View Suite", "15000", "2025-07-09");
            if (booked) {
                Toast.makeText(this, "Ocean View Suite Booked! 🛏️", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Booking failed. Try again.", Toast.LENGTH_SHORT).show();
            }
        });

        bookRoom2Btn.setOnClickListener(v -> {
            boolean booked = db.bookRoom("Deluxe Room", "12000", "2025-07-09");
            if (booked) {
                Toast.makeText(this, "Deluxe Room Booked! 🌟", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Booking failed. Try again.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
