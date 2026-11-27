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

public class ManageEmployeeBookings extends AppCompatActivity {
    //Adding the variables for the menu button
    DrawerLayout drawerLayout;
    ImageButton menuButton;
    NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_manage_employee_bookings);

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
}