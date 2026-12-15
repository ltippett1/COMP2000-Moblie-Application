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
import com.example.comp2000_moblieapplication.adapter.BookingAdapter;
import com.example.comp2000_moblieapplication.dao.BookingDao;
import com.example.comp2000_moblieapplication.models.Booking;

import java.util.List;
import java.util.Calendar;
import java.util.Locale;

import android.app.DatePickerDialog;
import android.widget.Button;
import android.widget.Toast;

public class ViewBookedRooms extends AppCompatActivity {
    //Adding the variables for the menu button
    DrawerLayout drawerLayout;
    ImageButton menuButton;
    NavigationView navigationView;
    RecyclerView rvBookings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_view_booked_rooms);

        //Connect to date filter
        Button dateFilter = findViewById(R.id.filterButton);

        dateFilter.setOnClickListener(v -> {
            dateBookings();
        });

        //Reset date filter
        Button resetFilter = findViewById(R.id.resetFilter);

        resetFilter.setOnClickListener(v -> {

            BookingDao bookingDao = new BookingDao(this);

            int userId = 1;

            List<Booking> allBookings =
                    bookingDao.getBookingsByUser(userId);

            BookingAdapter adapter =
                    new BookingAdapter(allBookings);

            rvBookings.setAdapter(adapter);

            Toast.makeText(
                    this,
                    "Filter Reset",
                    Toast.LENGTH_SHORT
            ).show();
        });

        //Link BookingAdapter
        rvBookings =
                findViewById(R.id.rvBookings);

        BookingDao bookingDao =
                new BookingDao(this);

        List<Booking> bookingList =
                bookingDao.getBookingsByUser(1);

        BookingAdapter bookingAdapter =
                new BookingAdapter(bookingList);

        rvBookings.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvBookings.setAdapter(
                bookingAdapter
        );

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
                        ViewBookedRooms.this,
                        BookRoom.class));
            } else if (id == R.id.nav_view_bookings) {

                startActivity(new Intent(
                        ViewBookedRooms.this,
                        ViewBookedRooms.class));
            } else if (id == R.id.nav_manage_bookings) {

                startActivity(new Intent(
                        ViewBookedRooms.this,
                        ManageEmployeeBookings.class));
            } else if (id == R.id.nav_room_availability) {

                startActivity(new Intent(
                        ViewBookedRooms.this,
                        ViewRoomAvailability.class));
            } else if (id == R.id.nav_logout) {

                startActivity(new Intent(
                        ViewBookedRooms.this,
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

    //Allow users to filter bookings via date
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

                            //Retrieve selected bookings
                            List<Booking> dateBookings =
                                    bookingDao.getBookingByDate(date);

                            int userId = 1;

                            List<Booking> filteredBookings =
                                    new java.util.ArrayList<>();

                            for (Booking booking : dateBookings) {

                                if (booking.getUserId() == userId) {
                                    filteredBookings.add(booking);
                                }
                            }

                            //Update recycler view
                            BookingAdapter adapter =
                                    new BookingAdapter(filteredBookings);

                            rvBookings.setAdapter(adapter);

                            Toast.makeText(
                                    this,
                                    "Found " + filteredBookings.size() + "bookings",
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