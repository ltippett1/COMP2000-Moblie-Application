package com.example.comp2000_moblieapplication.dao;

import android.content.Context;
import com.example.comp2000_moblieapplication.database.BookingDatabaseHelper;
import com.example.comp2000_moblieapplication.models.Booking;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
public class BookingDao {

    private BookingDatabaseHelper dbHelper;

    public BookingDao(Context context) {
        dbHelper = new BookingDatabaseHelper(context);
    }
    public void insertBooking(Booking booking) {
        SQLiteDatabase db =
                dbHelper.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        values.put("userId", booking.getUserId());
        values.put("roomId", booking.getRoomId());
        values.put("date", booking.getDate());
        values.put("startTime", booking.getStartTime());
        values.put("endTime", booking.getEndTime());
        values.put("reason", booking.getReason());
        values.put("status", booking.getStatus());

        db.insert(
                "bookings",
                null,
                values
        );
        db.close();

    }

    public List<Booking> getAllBookings() {

        List<Booking> bookingList =
                new ArrayList<>();

        SQLiteDatabase db =
                dbHelper.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM bookings",
                        null
                );

        if (cursor.moveToFirst()) {
            do {
                int bookingId = cursor.getInt(0);
                int userId = cursor.getInt(1);
                int roomId = cursor.getInt(2);

                String date = cursor.getString(3);
                String startTime = cursor.getString(4);
                String endTime = cursor.getString(5);

                String reason = cursor.getString(6);
                String status = cursor.getString(7);

                Booking booking = new Booking(
                        bookingId,
                        userId,
                        roomId,
                        date,
                        startTime,
                        endTime,
                        reason,
                        status
                );
                bookingList.add(booking);

            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();

        return bookingList;

    }

    public List<Booking> getBookingsByUser(int userId) {
        List<Booking> bookingList =
                new ArrayList<>();

        SQLiteDatabase db =
                dbHelper.getReadableDatabase();

        //SQL query to help find booking via userId
        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM bookings WHERE userId = ?",
                        new String[]{
                                String.valueOf(userId)
                        }
                );

        if (cursor.moveToFirst()) {
            do {
                int bookingId = cursor.getInt(0);
                int bookingUserId = cursor.getInt(1);
                int roomId = cursor.getInt(2);

                String date = cursor.getString(3);
                String startTime = cursor.getString(4);
                String endTime = cursor.getString(5);

                String reason = cursor.getString(6);
                String status = cursor.getString(7);

                Booking booking = new Booking(
                        bookingId,
                        bookingUserId,
                        roomId,
                        date,
                        startTime,
                        endTime,
                        reason,
                        status
                );
                bookingList.add(booking);

            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();

        return bookingList;

    }
//Change booking status
    public void updateBookingStatus(int bookingId, String status) {

        //Open the database
        SQLiteDatabase db =
                dbHelper.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        //Store status
        values.put(
                "status",
                status
        );

        //Update Booking
        db.update(
                "bookings",
                values,
                "bookingId = ?",
                new String[] {
                        String.valueOf(
                                bookingId
                        )
                }
        );

        //Close database
        db.close();
    }

    public void deleteBooking(int bookingId) {

        SQLiteDatabase db =
                dbHelper.getWritableDatabase();

        db.delete(
                "bookings",
                "bookingId = ?",
                new String[]{
                        String.valueOf(bookingId)
                }
        );
        db.close();

    }

    //Retrieve relevant bookings based on date user has selected
    public List<Booking> getBookingByDate(String date) {

        List<Booking> bookingList = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM bookings WHERE date = ?",
                new String[]{date}
        );

        if (cursor.moveToFirst()) {

            do {


                int bookingId = cursor.getInt(0);
                int userId = cursor.getInt(1);
                int roomId = cursor.getInt(2);
                String bookingDate = cursor.getString(3);
                String startTime = cursor.getString(4);
                String endTime = cursor.getString(5);
                String reason = cursor.getString(6);
                String status = cursor.getString(7);

                Booking booking = new Booking(
                        bookingId,
                        userId,
                        roomId,
                        bookingDate,
                        startTime,
                        endTime,
                        reason,
                        status
                );

                //Add booking to the list
                bookingList.add(booking);

            } while (cursor.moveToNext());

        }
            //Close database resources
            cursor.close();
            db.close();

        return bookingList;
    }
}
