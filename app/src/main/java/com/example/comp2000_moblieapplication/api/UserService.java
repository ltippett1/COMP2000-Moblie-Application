package com.example.comp2000_moblieapplication.api;

import android.content.Context;
import android.util.Log;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
public class UserService {

    private static final String BASE_URL = "http://10.240.72.69/comp2000/coursework/";

    private static final String STUDENT_ID = "25108221";

    private static RequestQueue requestQueue;

    //Initialise Volley request queue
    private static void initQueue(Context context) {

        if (requestQueue == null) {

            requestQueue = Volley.newRequestQueue(
                    context.getApplicationContext()
            );
        }
    }

    public static void getALlUsers(Context context) {

        initQueue(context);

        String url =
                BASE_URL + "read_all_users/" + STUDENT_ID;

        StringRequest request = new StringRequest(
                Request.Method.GET,
                url,

                response -> {
                    //Display the response in Logcat
                    Log.d("UsersAPI", "Response: " + response);
                },

                error -> {
                    Log.e(
                            "UsersAPI",
                            "Error retrieving users",
                            error
                    );
                }
        );

        requestQueue.add(request);
    }

}
