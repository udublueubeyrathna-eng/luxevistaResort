package com.example.luxevistaresort;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class ServiceBookingActivity extends AppCompatActivity {

    Spinner serviceSpinner;
    Button dateButton, timeButton, bookServiceButton;
    TextView bookingStatusText;

    String selectedDate = "";
    String selectedTime = "";
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_booking);

        serviceSpinner = findViewById(R.id.serviceSpinner);
        dateButton = findViewById(R.id.dateButton);
        timeButton = findViewById(R.id.timeButton);
        bookServiceButton = findViewById(R.id.bookServiceButton);
        bookingStatusText = findViewById(R.id.bookingStatusText);

        db = new DatabaseHelper(this);


        String[] services = {"Spa Treatment", "Fine Dining", "Poolside Cabana", "Guided Beach Tour"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, services);
        serviceSpinner.setAdapter(adapter);


        dateButton.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    ServiceBookingActivity.this,
                    (view, year1, month1, dayOfMonth) -> {
                        selectedDate = dayOfMonth + "/" + (month1 + 1) + "/" + year1;
                        dateButton.setText("Date: " + selectedDate);
                    },
                    year, month, day);
            datePickerDialog.show();
        });


        timeButton.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    ServiceBookingActivity.this,
                    (view, hourOfDay, minute1) -> {
                        selectedTime = String.format("%02d:%02d", hourOfDay, minute1);
                        timeButton.setText("Time: " + selectedTime);
                    },
                    hour, minute, true);
            timePickerDialog.show();
        });


        bookServiceButton.setOnClickListener(v -> {
            String selectedService = serviceSpinner.getSelectedItem().toString();

            if (selectedDate.isEmpty() || selectedTime.isEmpty()) {
                Toast.makeText(ServiceBookingActivity.this, "Please select date and time", Toast.LENGTH_SHORT).show();
            } else {
                boolean inserted = db.insertServiceBooking(selectedService, selectedDate, selectedTime);
                if (inserted) {
                    bookingStatusText.setText(" Reservation Confirmed!");
                    Toast.makeText(ServiceBookingActivity.this, "Service booked successfully!", Toast.LENGTH_SHORT).show();
                } else {
                    bookingStatusText.setText(" Reservation Failed");
                    Toast.makeText(ServiceBookingActivity.this, "Booking failed. Try again.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}