package com.example.comp2000_moblieapplication.api;

import android.content.Context;
import android.util.Log;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import com.example.comp2000_moblieapplication.models.User;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import org.json.JSONObject;

import java.lang.reflect.Type;
import java.util.List;
public class UserService {

    private static final String BASE_URL = "http://10.240.72.28/comp2000/coursework/";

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

    //Sends the API results back
    public interface UserCallback {

        void onSuccess(List<User> users);

        void onError(String message);
    }

    public static void getAllUsers(Context context, UserCallback callback) {

        initQueue(context);

        String url =
                BASE_URL + "read_all_users/" + STUDENT_ID;

        StringRequest request = new StringRequest(
                Request.Method.GET,
                url,

                response -> {
                    //Display the response in Logcat
                    try {
                        JSONObject jsonObject = new JSONObject(response);

                        //Extract users array
                        String usersJson =
                                jsonObject.getJSONArray("users").toString();

                        Gson gson = new Gson();

                        Type listType =
                                new TypeToken<List<User>>() {}.getType();

                        List<User> users =
                                gson.fromJson(usersJson, listType);

                        callback.onSuccess(users);

                        Log.d("UsersAPI", "Users retrieved: " + users.size());

                    } catch (Exception e) {

                        Log.e("UsersAPI", "Error parsing users", e);
                        callback.onError("Unable to read user data");
                    }
                },

                error -> {
                    Log.e(
                            "UsersAPI",
                            "Error retrieving users",
                            error
                    );

                    callback.onError("Unable to connect to the uni API");
                }
        );

        requestQueue.add(request);
    }

}
