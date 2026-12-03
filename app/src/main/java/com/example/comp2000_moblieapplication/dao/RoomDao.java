package com.example.comp2000_moblieapplication.dao;

import android.content.Context;

//Connecting to database
import com.example.comp2000_moblieapplication.database.BookingDatabaseHelper;

public class RoomDao {

    //Creating variable to store database
    private BookingDatabaseHelper dbHelper;

    //Constructor
    public RoomDao(Context context) {
        //Connect DAO to SQLite database
        dbHelper = new BookingDatabaseHelper(context);
    }

    public void insertRoom() {

    }

    public void getAllRooms() {

    }

    public void getRoomById() {

    }

    public void deleteRoom() {

    }
}
