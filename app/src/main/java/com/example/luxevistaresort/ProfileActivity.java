package com.example.luxevistaresort;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    EditText profileName, profileEmail, profilePassword;
    Button saveChangesBtn;
    DatabaseHelper db;
    String loggedInEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        profileName = findViewById(R.id.profileName);
        profileEmail = findViewById(R.id.profileEmail);
        profilePassword = findViewById(R.id.profilePassword);
        saveChangesBtn = findViewById(R.id.saveChangesBtn);

        db = new DatabaseHelper(this);


        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        loggedInEmail = prefs.getString("email", null);

        if (loggedInEmail != null) {

            User user = db.getUserByEmail(loggedInEmail);
            if (user != null) {
                profileName.setText(user.getName());
                profileEmail.setText(user.getEmail());
                profilePassword.setText(user.getPassword());
            }
        }

        saveChangesBtn.setOnClickListener(v -> {
            String newName = profileName.getText().toString().trim();
            String newPassword = profilePassword.getText().toString().trim();

            if (newName.isEmpty() || newPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                boolean updated = db.updateUser(loggedInEmail, newName, newPassword);
                if (updated) {
                    Toast.makeText(this, "Profile updated successfully", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Update failed", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
