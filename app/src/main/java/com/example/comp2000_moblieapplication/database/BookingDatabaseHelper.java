package com.example.comp2000_moblieapplication.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BookingDatabaseHelper extends SQLiteOpenHelper {
    //Database Information
    private static final String DATABASE_NAME = "Comp2000.db";
    private static final int DATABASE_VERSION = 3;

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

        //Insert default rooms
        db.execSQL(
                "INSERT INTO rooms VALUES " +
                        "(1, 'Meeting Room 1', 'Meeting', 4)"
        );

        db.execSQL(
                "INSERT INTO rooms VALUES " +
                        "(2, 'Meeting Room 2', 'Meeting', 6)"
        );

        db.execSQL(
                "INSERT INTO rooms VALUES " +
                        "(3, 'Meeting Room 3', 'Meeting', 8)"
        );

        db.execSQL(
                "INSERT INTO rooms VALUES " +
                        "(4, 'Meeting Room 4', 'Meeting', 10)"
        );

        db.execSQL(
                "INSERT INTO rooms VALUES " +
                        "(5, 'Meeting Room 5', 'Meeting', 12)"
        );

        db.execSQL(
                "INSERT INTO rooms VALUES " +
                        "(6, 'Seminar Room A', 'Seminar', 25)"
        );

        db.execSQL(
                "INSERT INTO rooms VALUES " +
                        "(7, 'Seminar Room B', 'Seminar', 40)"
        );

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

        //Insert default booking data
        db.execSQL(
                "INSERT INTO bookings " +
                        "(userId, roomId, date, startTime, endTime, reason, status) " +
                        "VALUES (1, 1, '2026-12-10', '09:00', '10:00', 'Team Meeting', 'Pending')"
        );

        db.execSQL(
                "INSERT INTO bookings " +
                        "(userId, roomId, date, startTime, endTime, reason, status) " +
                        "VALUES (2, 3, '2026-12-11', '13:00', '14:00', 'Project Planning', 'Approved')"
        );

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS rooms");
        db.execSQL("DROP TABLE IF EXISTS bookings");

        onCreate(db);
    }
}
