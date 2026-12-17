package com.example.comp2000_moblieapplication.activities;

import android.app.AlertDialog;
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

import com.example.comp2000_moblieapplication.adapter.AvailabilityAdapter;
import com.example.comp2000_moblieapplication.dao.BookingDao;
import com.example.comp2000_moblieapplication.dao.RoomDao;
import com.example.comp2000_moblieapplication.models.Booking;
import com.example.comp2000_moblieapplication.models.Room;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.widget.Button;
import android.widget.Toast;

import java.util.Calendar;
import java.util.Locale;

import java.util.List;

public class ViewRoomAvailability extends AppCompatActivity {
    //Adding the variables for the menu button
    DrawerLayout drawerLayout;
    ImageButton menuButton;
    NavigationView navigationView;
    RecyclerView rvAvailability;

    Button availabilityDate;
    Button availabilityStartTime;
    Button availabilityEndTime;
    Button statusFilter;

    private String selectedDate = null;
    private String selectedStartTime = null;
    private String selectedEndTime = null;

    private AvailabilityAdapter availabilityAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_view_room_availability);

        //Connect buttons
        availabilityDate = findViewById(R.id.availabilityDate);
        availabilityStartTime = findViewById(R.id.availabilityStartTime);
        availabilityEndTime = findViewById(R.id.availabilityEndTime);
        statusFilter = findViewById(R.id.statusFilter);

        //This will allow users to filter rooms by availability
        statusFilter.setOnClickListener(v -> {

            String[] options = {
                    "All Rooms",
                    "Booked Rooms",
                    "Available Rooms"
            };

            new AlertDialog.Builder(this)
                    .setTitle("Filter Rooms")
                    .setItems(options, (dialog, which) -> {

                        String selectedFilter;

                        if (which == 1) {
                            selectedFilter = "Booked";
                        } else if (which == 2) {
                            selectedFilter = "Available";
                        } else {
                            selectedFilter = "All";
                        }

                        availabilityAdapter.updateStatusFilter(
                                selectedFilter
                        );

                        statusFilter.setText(options[which]);
                    }).show();
        });

        //Date Picker
        availabilityDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();

            DatePickerDialog datePickerDialog =
                    new DatePickerDialog(
                            this,
                            (view, year, month, dayofMonth) -> {

                                String date = String.format(
                                        Locale.getDefault(),
                                        "%02d/%02d/%04d",
                                        dayofMonth,
                                        month + 1,
                                        year
                                );

                                availabilityDate.setText(date);

                                //Save selected date
                                selectedDate = date;

                                //Refresh availability
                                availabilityAdapter.updateSelectedPeriod(
                                        selectedDate,
                                        selectedStartTime,
                                        selectedEndTime
                                );
                            },
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)
                    ) ;
            datePickerDialog.show();
        });

        //Allow users to select a start time
        availabilityStartTime.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            TimePickerDialog timePickerDialog =
                    new TimePickerDialog(
                            this,
                            (view, hourOfDay, minute) -> {

                                String time = String.format(
                                        Locale.getDefault(),
                                        "%02d:%02d",
                                        hourOfDay,
                                        minute
                                );
                                availabilityStartTime.setText(time);

                                //Save selected start time
                                selectedStartTime = time;

                                availabilityAdapter.updateSelectedPeriod(
                                        selectedDate,
                                        selectedStartTime,
                                        selectedEndTime
                                );
                            },
                            calendar.get(Calendar.HOUR_OF_DAY),
                            calendar.get(Calendar.MINUTE),
                            true
                            );
                            timePickerDialog.show();

        });

        //Select an end time
        availabilityEndTime.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            TimePickerDialog timePickerDialog =
                    new TimePickerDialog(
                            this,
                            (view, hourOfDay, minute) -> {

                                String time = String.format(
                                        Locale.getDefault(),
                                        "%02d:%02d",
                                        hourOfDay,
                                        minute
                                );

                                availabilityEndTime.setText(time);

                                //Save selected end time
                                selectedEndTime = time;

                                availabilityAdapter.updateSelectedPeriod(
                                        selectedDate,
                                        selectedStartTime,
                                        selectedEndTime
                                );
                            },
                            calendar.get(Calendar.HOUR_OF_DAY),
                            calendar.get(Calendar.MINUTE),
                            true
                            );
                    timePickerDialog.show();
        });

        rvAvailability =
                findViewById(R.id.rvAvailability);

        RoomDao roomDao =
                new RoomDao(this);

        BookingDao bookingDao =
                new BookingDao(this);

        List<Room> roomList =
                roomDao.getAllRooms();

        List<Booking> bookingList =
                bookingDao.getAllBookings();

        availabilityAdapter =
                new AvailabilityAdapter(
                        roomList,
                        bookingList,
                        selectedDate,
                        selectedStartTime,
                        selectedEndTime

                );

        rvAvailability.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvAvailability.setAdapter(availabilityAdapter);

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
                        ViewRoomAvailability.this,
                        BookRoom.class));
            }

            else if (id == R.id.nav_view_bookings) {

                startActivity(new Intent(
                        ViewRoomAvailability.this,
                        ViewBookedRooms.class));
            }

            else if (id == R.id.nav_manage_bookings) {

                startActivity(new Intent(
                        ViewRoomAvailability.this,
                        ManageEmployeeBookings.class));
            }

            else if (id == R.id.nav_room_availability) {

                startActivity(new Intent(
                        ViewRoomAvailability.this,
                        ViewRoomAvailability.class));
            }

            else if (id == R.id.nav_logout) {

                startActivity(new Intent(
                        ViewRoomAvailability.this,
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
}