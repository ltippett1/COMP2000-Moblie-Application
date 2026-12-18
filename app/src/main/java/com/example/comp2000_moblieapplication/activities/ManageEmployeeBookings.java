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
import com.google.android.material.navigation.NavigationView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.comp2000_moblieapplication.dao.BookingDao;
import com.example.comp2000_moblieapplication.models.Booking;
import com.example.comp2000_moblieapplication.adapter.ManagerBookingAdapter;

import java.util.ArrayList;
import java.util.List;

//Allow clickable date
import android.app.DatePickerDialog;
import android.widget.Toast;
import android.widget.Button;
import java.util.Calendar;
import java.util.Locale;

public class ManageEmployeeBookings extends AppCompatActivity {
    //Adding the variables for the menu button
    DrawerLayout drawerLayout;
    ImageButton menuButton;
    NavigationView navigationView;
    RecyclerView rvManagerBookings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_manage_employee_bookings);

        //Call date button method
        Button dateFilter = findViewById(R.id.dateFilter);

        dateFilter.setOnClickListener(v -> {
            dateBookings();
        });

        //Reset date button
        Button resetFilter = findViewById(R.id.resetFilter);

        resetFilter.setOnClickListener(v -> {

            //Retrieve bookings
            BookingDao bookingDao = new BookingDao(this);

            List<Booking> allBookings =
                    getPendingBookings(bookingDao.getAllBookings());

            //An adapter containing all the bookings
            ManagerBookingAdapter adapter =
                    new ManagerBookingAdapter(
                            allBookings,
                            this
                    );

            rvManagerBookings.setAdapter(adapter);

            Toast.makeText(
                    this,
                    "Filter Reset",
                    Toast.LENGTH_SHORT
            ).show();
        });

        rvManagerBookings =
                findViewById(R.id.rvManagerBookings);

        BookingDao bookingDao =
                new BookingDao(this);

        List<Booking> bookingList =
                getPendingBookings(bookingDao.getAllBookings());

        ManagerBookingAdapter adapter =
                new ManagerBookingAdapter(
                        bookingList,
                        this
                );

        rvManagerBookings.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvManagerBookings.setAdapter(adapter);

        //to find the variables
        drawerLayout = findViewById(R.id.main);
        menuButton = findViewById(R.id.menuButton);
        navigationView = findViewById(R.id.navigationView);

        //This will open the drawer when clicked by the user
        menuButton.setOnClickListener(v -> {
            drawerLayout.openDrawer(GravityCompat.START);
        });

        //This will take users to the page they click
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_book_room) {
                startActivity(new Intent(
                        ManageEmployeeBookings.this,
                        BookRoom.class));
            }

            else if (id == R.id.nav_view_bookings) {

                startActivity(new Intent(
                        ManageEmployeeBookings.this,
                        ViewBookedRooms.class));
            }

            else if (id == R.id.nav_manage_bookings) {

                startActivity(new Intent(
                        ManageEmployeeBookings.this,
                        ManageEmployeeBookings.class));
            }

            else if (id == R.id.nav_room_availability) {

                startActivity(new Intent(
                        ManageEmployeeBookings.this,
                        ViewRoomAvailability.class));
            }

            else if (id == R.id.nav_logout) {

                startActivity(new Intent(
                        ManageEmployeeBookings.this,
                        MainActivity.class));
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

    //Only show bookings waiting for approval
    private List<Booking> getPendingBookings(List<Booking> bookings) {

        List<Booking> pendingBookings = new ArrayList<>();

        for (Booking booking : bookings) {

            if ("Pending".equalsIgnoreCase(booking.getStatus())) {
                pendingBookings.add(booking);
            }
        }
        return pendingBookings;
    }

    //Allow manager to select a date to find certain rooms
    private void dateBookings() {

        Calendar calendar = Calendar.getInstance();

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

                                //Open the database
                                BookingDao bookingDao = new BookingDao(this);

                                //Retrieve bookings based on dates
                                List<Booking> filteredBookings =
                                        getPendingBookings(bookingDao.getBookingByDate(date));

                                ManagerBookingAdapter adapter =
                                        new ManagerBookingAdapter(
                                                filteredBookings,
                                                this
                                        );

                                //Update adapter
                                rvManagerBookings.setAdapter(adapter);

                                //Show selected date message
                                Toast.makeText(
                                        this,
                                        "Found " + filteredBookings.size() + " bookings",

                                        Toast.LENGTH_SHORT
                                ).show();

                            },
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)
                    );

            datePickerDialog.show();

        }
    }
