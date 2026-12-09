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

import com.example.comp2000_moblieapplication.adapter.AvailabilityAdapter;
import com.example.comp2000_moblieapplication.dao.BookingDao;
import com.example.comp2000_moblieapplication.dao.RoomDao;
import com.example.comp2000_moblieapplication.models.Booking;
import com.example.comp2000_moblieapplication.models.Room;

import java.util.List;

public class ViewRoomAvailability extends AppCompatActivity {
    //Adding the variables for the menu button
    DrawerLayout drawerLayout;
    ImageButton menuButton;
    NavigationView navigationView;
    RecyclerView rvAvailability;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_view_room_availability);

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

        AvailabilityAdapter adapter =
                new AvailabilityAdapter(
                        roomList,
                        bookingList
                );

        rvAvailability.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvAvailability.setAdapter(adapter);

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