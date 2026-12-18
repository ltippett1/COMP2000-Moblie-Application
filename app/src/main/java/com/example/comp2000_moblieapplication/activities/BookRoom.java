package com.example.comp2000_moblieapplication.activities;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.comp2000_moblieapplication.R;
import android.widget.ImageButton;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.comp2000_moblieapplication.dao.BookingDao;
import com.example.comp2000_moblieapplication.dao.RoomDao;
import com.google.android.material.navigation.NavigationView;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.widget.EditText;
import android.widget.Toast;
import android.view.View;

import com.example.comp2000_moblieapplication.models.Booking;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.comp2000_moblieapplication.adapter.RoomAdapter;
import com.example.comp2000_moblieapplication.models.Room;
import java.util.List;

//Allow clickable dates and times
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import java.util.Calendar;
import java.util.Locale;

import com.example.comp2000_moblieapplication.session.SessionManager;

/*
//Test Room database
import com.example.comp2000_moblieapplication.models.Room;


 */

/*
//Test Read all User Api

import com.example.comp2000_moblieapplication.repository.UserRepository;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


 */
/*
//Test Booking database
import com.example.comp2000_moblieapplication.models.Booking;
import com.example.comp2000_moblieapplication.dao.BookingDao;
import android.util.Log;

 */

public class BookRoom extends AppCompatActivity {
    //Adding the variables for the menu button
    DrawerLayout drawerLayout;
    ImageButton menuButton;
    NavigationView navigationView;

    RecyclerView rvRooms;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_book_room);

        SessionManager sessionManager = new SessionManager(this);

        if (sessionManager.getRole() == null) {

            Intent intent = new Intent(
                    BookRoom.this,
                    MainActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
            return;
        }

        rvRooms = findViewById(R.id.rvRooms);

        RoomDao roomDao =
                new RoomDao(this);

        List<Room> roomList =
                roomDao.getAllRooms();

        RoomAdapter roomAdapter =
                new RoomAdapter(
                        roomList,
                        room -> {
                            showBookingDialog(room);
                        });

        rvRooms.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvRooms.setAdapter(roomAdapter);

/*
        //Testing Api
        Log.d("API_TEST", "Reached API test code");

        UserRepository userRepository =
                new UserRepository();

        Call<Object> call =
                userRepository
                        .getApiService()
                        .getAllUsers("25108221");

        call.enqueue(new Callback<Object>() {
            @Override
            public void onResponse(
                    Call<Object> call,
                    Response<Object> response) {

                Log.d(
                        "API_TEST",
                        "Response recieved"
                );

                if (response.body() != null) {
                    Log.d(
                            "API_TEST",
                            response.body().toString()
                    );
                }
                else {
                    Log.d(
                            "API_TEST",
                            "Body was null"
                    );
                }
            }

            @Override
            public void onFailure(
                    Call<Object> call,
                    Throwable t) {

                Log.e(
                        "API_TEST",
                        "Failure: " + t.getMessage()
                );
            }
        });

 */

/*
        //Testing room database

        Log.d("BOOK_ROOM_TEST", "BookRoom activity has opened!");

        RoomDao roomDao = new RoomDao(this);

        List<Room> rooms = roomDao.getAllRooms();

        Log.d(
                "ROOM_TEST",
                "Number of rooms: " + rooms.size()
        );

        for (Room room : rooms) {
            Log.d(
                    "ROOM_TEST",
                    room.getRoomName()
            );
        }

 */
/*
        //Booking database testing
        BookingDao bookingDao =
                new BookingDao(this);

        List<Booking> bookings =
                bookingDao.getAllBookings();

        Log.d(
                "BOOKING_TEST",
                "Bookings = " + bookings.size()
        );

 */

        //to find the variables
        drawerLayout = findViewById(R.id.main);
        menuButton = findViewById(R.id.menuButton);
        navigationView = findViewById(R.id.navigationView);

        //Stop employees seeing manager pages
        boolean isManager = sessionManager.isManager();

        navigationView.getMenu()
                .findItem(R.id.nav_manage_bookings)
                        .setVisible(isManager);

        navigationView.getMenu()
                .findItem(R.id.nav_room_availability)
                        .setVisible(isManager);

        //This will open the drawer when clicked by the user
        menuButton.setOnClickListener(v -> {
            drawerLayout.openDrawer(GravityCompat.START);
        });

        //This will take users to the page they click
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_book_room) {
                startActivity(new Intent(
                        BookRoom.this,
                        BookRoom.class));
            }

            else if (id == R.id.nav_view_bookings) {

                startActivity(new Intent(
                        BookRoom.this,
                        ViewBookedRooms.class));
            }

            else if (id == R.id.nav_manage_bookings) {

                if (sessionManager.isManager()) {

                    startActivity(new Intent(
                            BookRoom.this,
                            ManageEmployeeBookings.class));
                } else {
                    Toast.makeText(
                            this,
                            "Manager access only",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }

            else if (id == R.id.nav_room_availability) {

                if (sessionManager.isManager()) {

                    startActivity(new Intent(
                            BookRoom.this,
                            ViewRoomAvailability.class));
                } else {
                    Toast.makeText(
                            this,
                            "Manager access only",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }

            else if (id == R.id.nav_logout) {

                sessionManager.logout();

                Intent intent = new Intent(
                        BookRoom.this,
                        MainActivity.class
                );

                intent.setFlags(
                        Intent.FLAG_ACTIVITY_NEW_TASK |
                                Intent.FLAG_ACTIVITY_CLEAR_TASK
                );

                startActivity(intent);
                finish();

            }
            drawerLayout.closeDrawer(GravityCompat.START);

            return true;
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    //Create the booking workflow and allow button to work
    private void showBookingDialog(Room room) {

        View dialogView =
                LayoutInflater.from(this)
                        .inflate(
                                R.layout.dialog_booking,
                                null
                        );

        EditText etDate =
                dialogView.findViewById(
                        R.id.etDate
                );

        //Select date
        etDate.setOnClickListener(v -> {
            Calendar calendar =
                    Calendar.getInstance();

            DatePickerDialog datePickerDialog =
                    new DatePickerDialog(
                            this,
                            (view, year, month, dayOfMonth) -> {

                                String date =
                                        String.format(
                                                Locale.getDefault(),
                                                "%02d/%02d/%04d",
                                                dayOfMonth,
                                                month + 1,
                                                year
                                        );

                                etDate.setText(date);

                            },
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)
                            );

                            datePickerDialog.show();
        });

        EditText etStartTime =
                dialogView.findViewById(
                        R.id.etStartTime
                );

        //Select start time
        etStartTime.setOnClickListener(v -> {

            Calendar calendar =
                    Calendar.getInstance();

            TimePickerDialog timePickerDialog =
                    new TimePickerDialog(
                            this,
                            (view, hourOfDay, minute) -> {

                                String time =
                                        String.format(
                                                Locale.getDefault(),
                                                "%02d:%02d",
                                                hourOfDay,
                                                minute
                                        );

                                etStartTime.setText(time);

                            },
                            calendar.get(Calendar.HOUR_OF_DAY),
                            calendar.get(Calendar.MINUTE),
                            true);

                            timePickerDialog.show();

        });



        EditText etEndTime =
                dialogView.findViewById(
                        R.id.etEndTime
                );

        //Select end time
        etEndTime.setOnClickListener(v -> {

            Calendar calendar =
                    Calendar.getInstance();

            TimePickerDialog timePickerDialog =
                    new TimePickerDialog(
                            this,
                            (view, hourOfDay, minute) -> {

                                String time =
                                        String.format(
                                                Locale.getDefault(),
                                                "%02d:%02d",
                                                hourOfDay,
                                                minute
                                        );

                                etEndTime.setText(time);

                            },
                            calendar.get(Calendar.HOUR_OF_DAY),
                            calendar.get(Calendar.MINUTE),
                            true);

            timePickerDialog.show();

        });

        EditText etReason =
                dialogView.findViewById(
                        R.id.etReason
                );

        //To confirm room booking
        new AlertDialog.Builder(this)

                .setTitle(
                        "Book " +
                                room.getRoomName())

                .setView(dialogView)

                .setNegativeButton(
                        "Cancel",
                        null
                )

                .setPositiveButton(
                        "Confirm",
                        (dialog, which) -> {
                            String date =
                                    etDate.getText().toString();

                            String startTime =
                                    etStartTime.getText().toString();

                            String endTime =
                                    etEndTime.getText().toString();

                            String reason =
                                    etReason.getText().toString();

                            Booking booking =
                                    new Booking(
                                            0,
                                            1,
                                            room.getRoomId(),
                                            date,
                                            startTime,
                                            endTime,
                                            reason,
                                            "Pending"
                                    );

                            BookingDao bookingDao =
                                    new BookingDao(this);

                            bookingDao.insertBooking(booking);
/*
                            //Test if booking was saved
                            List<Booking> bookings =
                                    bookingDao.getAllBookings();

                            Toast.makeText(
                                    this,
                                    "Total bookings: " + bookings.size(),
                                    Toast.LENGTH_LONG
                            ).show();

 */

                            Toast.makeText(
                                    this,
                                    "Booking Created",
                                    Toast.LENGTH_SHORT
                            ).show();


                        })
                .show();

    }
}

