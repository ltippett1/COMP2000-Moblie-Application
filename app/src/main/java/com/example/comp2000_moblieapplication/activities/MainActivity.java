package com.example.comp2000_moblieapplication.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.comp2000_moblieapplication.R;
import com.example.comp2000_moblieapplication.api.UserService;
import com.example.comp2000_moblieapplication.models.User;
import com.example.comp2000_moblieapplication.session.SessionManager;

import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.List;
import android.util.Log;

public class MainActivity extends AppCompatActivity {

    Button loginButton;
    EditText email;
    EditText password;
    private List<User> apiUsers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        //Connecting the login fields
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);

        //Test retrieving users from the uni API
        UserService.getAllUsers(this, new UserService.UserCallback() {
            @Override
            public void onSuccess(List<User> users) {

                apiUsers = users;

                Log.d(
                        "UsersAPI",
                        "MainActivity received " + users.size() + " users"
                );
            }

            @Override
            public void onError(String message) {

                Log.e("usersAPI", message);

                Toast.makeText(
                        MainActivity.this,
                        "Unable to load test accounts",
                        Toast.LENGTH_SHORT
                ).show();
            }

            }
        );

        //Link the button to my id in the XML file so once they login in they get taken to the right page
        loginButton = findViewById(R.id.loginButton);
        loginButton.setOnClickListener(v -> {

            String enteredEmail =
                    email.getText().toString().trim();

            String enteredPassword =
                    password.getText().toString();

            if (enteredEmail.isEmpty()) {
                email.setError("Please enter your email");
                return;
            }

            if (enteredPassword.isEmpty()) {
                password.setError("Please enter your password");
                return;
            }

            if (apiUsers == null) {
                Toast.makeText(
                        this,
                        "Please wait for the API to load",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            User selectedUser = null;

            for (User user : apiUsers) {
                if (enteredEmail.equalsIgnoreCase(user.getEmail())) {
                    selectedUser = user;
                    break;
                }
            }

            if (selectedUser == null) {
                email.setError("Test account not found");
                return;
            }

            //Check account password
            if (selectedUser.getPassword() == null ||
                !enteredPassword.equals(selectedUser.getPassword())) {

                password.setError("Incorrect email or password");
                return;
            }

            String role = selectedUser.getUserType();

            if (!"Employee".equalsIgnoreCase(role) &&
            !"Manager".equalsIgnoreCase(role)) {

                Toast.makeText(
                        this,
                        "Unknown account role",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            SessionManager sessionManager =
                    new SessionManager(this);

            sessionManager.saveRole(role);

            Intent intent = new Intent(
                    MainActivity.this,
                    BookRoom.class
            );

            startActivity(intent);
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}