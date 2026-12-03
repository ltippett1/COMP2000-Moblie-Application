package com.example.comp2000_moblieapplication.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BookingDatabaseHelper extends SQLiteOpenHelper {
    //Database Information
    private static final String DATABASE_NAME = "Comp2000.db";
    private static final int DATABASE_VERSION = 1;

    //Constructor
    public BookingDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        //Room Table
        String CREATE_ROOMS_TABLE =
                "CREATE TABLE rooms (" +
                        "roomId INTEGER PRIMARY KEY, " +
                        "roomName TEXT, " +
                        "roomType TEXT, " +
                        "capacity INTEGER)";

        db.execSQL(CREATE_ROOMS_TABLE);

        //Bookings Table
        String CREATE_BOOKINGS_TABLE =
                "CREATE TABLE bookings (" +
                        "bookingId INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "userId INTEGER, " +
                        "roomId INTEGER, " +
                        "date TEXT, " +
                        "startTime TEXT, " +
                        "endTime TEXT, " +
                        "reason TEXT, " +
                        "status TEXT)";

        db.execSQL(CREATE_BOOKINGS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS rooms");
        db.execSQL("DROP TABLE IF EXISTS bookings");

        onCreate(db);
    }
}
