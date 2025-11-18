package com.example.luxevistaresort;

import android.database.Cursor;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MyBookingsActivity extends AppCompatActivity {

    DatabaseHelper db;
    LinearLayout bookingListLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        db = new DatabaseHelper(this);
        bookingListLayout = findViewById(R.id.bookingListLayout);

        loadRoomBookings();
        loadServiceBookings();
    }

    private void loadRoomBookings() {
        Cursor cursor = db.getAllRoomBookings();

        if (cursor != null && cursor.moveToFirst()) {
            TextView roomTitle = new TextView(this);
            roomTitle.setText("🏨 Room Bookings");
            roomTitle.setTextSize(20);
            roomTitle.setTypeface(null, Typeface.BOLD);
            roomTitle.setPadding(0, 20, 0, 10);
            bookingListLayout.addView(roomTitle);

            do {
                String room = cursor.getString(cursor.getColumnIndexOrThrow("room_name"));
                String price = cursor.getString(cursor.getColumnIndexOrThrow("price"));
                String date = cursor.getString(cursor.getColumnIndexOrThrow("booking_date"));

                TextView roomBooking = new TextView(this);
                roomBooking.setText("🛏️ Room: " + room +
                        "\n💵 Price: " + price +
                        "\n📅 Date: " + date);
                roomBooking.setPadding(20, 15, 20, 15);
                roomBooking.setBackgroundColor(0xFFE0F7FA); // light cyan background
                roomBooking.setTextSize(16);

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT);
                params.setMargins(0, 10, 0, 20);
                roomBooking.setLayoutParams(params);

                bookingListLayout.addView(roomBooking);

            } while (cursor.moveToNext());
        }
    }

    private void loadServiceBookings() {
        Cursor cursor = db.getAllServiceBookings();

        if (cursor != null && cursor.moveToFirst()) {
            TextView serviceTitle = new TextView(this);
            serviceTitle.setText("💆 Service Bookings");
            serviceTitle.setTextSize(20);
            serviceTitle.setTypeface(null, Typeface.BOLD);
            serviceTitle.setPadding(0, 30, 0, 10);
            bookingListLayout.addView(serviceTitle);

            do {
                String service = cursor.getString(cursor.getColumnIndexOrThrow("service"));
                String date = cursor.getString(cursor.getColumnIndexOrThrow("date"));
                String time = cursor.getString(cursor.getColumnIndexOrThrow("time"));

                TextView serviceBooking = new TextView(this);
                serviceBooking.setText("💆 Service: " + service +
                        "\n📅 Date: " + date +
                        "\n🕒 Time: " + time);
                serviceBooking.setPadding(20, 15, 20, 15);
                serviceBooking.setBackgroundColor(0xFFFFF3E0); // light orange background
                serviceBooking.setTextSize(16);

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT);
                params.setMargins(0, 10, 0, 20);
                serviceBooking.setLayoutParams(params);

                bookingListLayout.addView(serviceBooking);

            } while (cursor.moveToNext());
        } else if (bookingListLayout.getChildCount() == 1) {

            TextView empty = new TextView(this);
            empty.setText("You don't have any bookings yet.");
            empty.setPadding(0, 40, 0, 20);
            bookingListLayout.addView(empty);
        }
    }
}
