package com.example.comp2000_moblieapplication.dao;

import android.content.Context;

//Connecting to database
import com.example.comp2000_moblieapplication.database.BookingDatabaseHelper;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.example.comp2000_moblieapplication.models.Room;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

public class RoomDao {

    //Creating variable to store database
    private BookingDatabaseHelper dbHelper;

    //Constructor
    public RoomDao(Context context) {
        //Connect DAO to SQLite database
        dbHelper = new BookingDatabaseHelper(context);
    }
//Create Room (C in CRUD)
    public void insertRoom(Room room) {
        //Open the database to allow data to be inserted or updated
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("roomId", room.getRoomId());
        values.put("roomName", room.getRoomName());
        values.put("roomType", room.getRoomType());
        values.put("capacity", room.getCapacity());

        db.insert("rooms", null, values);
        //Close the database to help prevent resource leaks
        db.close();
    }
//Read Rooms (R in CRUD)
    public List<Room> getAllRooms() {
        List<Room> roomList = new ArrayList<>();

        //Open database
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        //This will retrieve everything from the rooms table
        Cursor cursor =
                db.rawQuery("SELECT * FROM rooms", null);

        if (cursor.moveToFirst()) {
            do {
                int roomId =
                        cursor.getInt(0);
                String roomName =
                        cursor.getString(1);
                String roomType =
                        cursor.getString(2);
                int capacity =
                        cursor.getInt(3);

                Room room = new Room(
                        roomId,
                        roomName,
                        roomType,
                        capacity
                );
                roomList.add(room);

            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();

        return roomList;
    }
//Help retrieve a specific room
//Read operation
    public Room getRoomById(int id) {
        //Open the database
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        //Get a certain room id
        Cursor cursor = db.rawQuery(
                "SELECT * FROM rooms WHERE roomId = ?",
                new String[]{String.valueOf(id)}
        );

        //Check if room exists
        if (cursor.moveToFirst()) {
            int roomId = cursor.getInt(0);
            String roomName = cursor.getString(1);
            String roomType = cursor.getString(2);
            int capacity = cursor.getInt(3);

            Room room = new Room(
                    roomId,
                    roomName,
                    roomType,
                    capacity
            );
            cursor.close();
            db.close();

            return room;
        }
        cursor.close();
        db.close();

        return null;
    }

//Adding an update room feature in as even though the rooms for the coursework is fixed if the business was to expand they can add more rooms and change the capacity
public void updateRoom(Room room) {
    //Open the database
    SQLiteDatabase db = dbHelper.getWritableDatabase();

    ContentValues values = new ContentValues();

    //Updated data
        //Not roomId as would automatically get inserted as it is a primary key
    values.put("roomName", room.getRoomName());
    values.put("roomType", room.getRoomType());
    values.put("capacity", room.getCapacity());

    //Update capacity of a room
    db.update(
            "rooms",
            values,
            "roomId = ?",
            new String[] {
                    String.valueOf(room.getRoomId())
            }
    );
    db.close();
}
//Delete operation in CRUD
    public void deleteRoom(int roomId) {
        //Open database
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        //Delete room
        db.delete(
                "rooms",
                "roomId = ?",
                new String[]{
                        String.valueOf(roomId)
                }
        );
        db.close();
    }
}
