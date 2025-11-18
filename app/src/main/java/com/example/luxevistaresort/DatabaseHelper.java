package com.example.luxevistaresort;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "LuxeVista.db";
    public static final int DATABASE_VERSION = 2;

    public static final String USER_TABLE = "users";
    public static final String ROOM_BOOKINGS_TABLE = "room_bookings";
    public static final String SERVICE_BOOKINGS_TABLE = "service_bookings";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Users table
        String createUserTable = "CREATE TABLE " + USER_TABLE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "email TEXT UNIQUE, " +
                "password TEXT, " +
                "preference TEXT, " +
                "travel_dates TEXT)";
        db.execSQL(createUserTable);

        // Room bookings table
        String createRoomBookingTable = "CREATE TABLE " + ROOM_BOOKINGS_TABLE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "room_name TEXT, " +
                "price TEXT, " +
                "booking_date TEXT)";
        db.execSQL(createRoomBookingTable);


        String createServiceBookingTable = "CREATE TABLE " + SERVICE_BOOKINGS_TABLE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "service TEXT, " +
                "date TEXT, " +
                "time TEXT)";
        db.execSQL(createServiceBookingTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + USER_TABLE);
        db.execSQL("DROP TABLE IF EXISTS " + ROOM_BOOKINGS_TABLE);
        db.execSQL("DROP TABLE IF EXISTS " + SERVICE_BOOKINGS_TABLE);
        onCreate(db);
    }

    public boolean registerUser(String name, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("email", email);
        values.put("password", password);
        values.put("preference", "");
        values.put("travel_dates", "");
        long result = db.insert(USER_TABLE, null, values);
        return result != -1;
    }


    public boolean loginUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + USER_TABLE + " WHERE email=? AND password=?",
                new String[]{email, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }


    public Cursor getUserProfile(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + USER_TABLE + " WHERE email=?", new String[]{email});
    }


    public User getUserByEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + USER_TABLE + " WHERE email=?", new String[]{email});
        if (cursor.moveToFirst()) {
            String name = cursor.getString(cursor.getColumnIndex("name"));
            String password = cursor.getString(cursor.getColumnIndex("password"));
            cursor.close();
            return new User(name, email, password);
        }
        cursor.close();
        return null;
    }


    public boolean updateUser(String email, String newName, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", newName);
        values.put("password", newPassword);
        int rows = db.update(USER_TABLE, values, "email=?", new String[]{email});
        return rows > 0;
    }


    public boolean updateUserProfile(String email, String name, String preference, String travelDates) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("preference", preference);
        values.put("travel_dates", travelDates);
        int rows = db.update(USER_TABLE, values, "email=?", new String[]{email});
        return rows > 0;
    }


    public boolean bookRoom(String roomName, String price, String bookingDate) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("room_name", roomName);
        values.put("price", price);
        values.put("booking_date", bookingDate);
        long result = db.insert(ROOM_BOOKINGS_TABLE, null, values);
        return result != -1;
    }

    public Cursor getAllRoomBookings() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + ROOM_BOOKINGS_TABLE, null);
    }


    public boolean insertServiceBooking(String service, String date, String time) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("service", service);
        values.put("date", date);
        values.put("time", time);
        long result = db.insert(SERVICE_BOOKINGS_TABLE, null, values);
        return result != -1;
    }

    public Cursor getAllServiceBookings() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + SERVICE_BOOKINGS_TABLE, null);
    }
}
