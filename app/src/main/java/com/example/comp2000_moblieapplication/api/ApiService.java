package com.example.comp2000_moblieapplication.api;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

import com.example.comp2000_moblieapplication.models.User;

public interface ApiService {
    //acts as a template
    @GET("read_all_users/{student_id}")
    Call<Object> getAllUsers(
            @Path("student_id") String studentId
    );

    @GET("read_user/{student_id}/{user_id}")
    Call<Object> getUser(
            @Path("student_id") String studentId,
            @Path("user_id") String userId
    );

    @POST("create_user/{student_id}")
    Call<Object> createUser(
            @Path("student_id") String studentId,
            @Body User user
            );

    @PUT("update_user/{student_id}/{user_id}")
    Call<Object> updateUser(
            @Path("student_id") String studentId,
            @Path("user_id") String userId,
            @Body User user
    );

    @DELETE("delete_user/{student_id}/{user_id}")
    Call<Object> deleteUser(
            @Path("student_id") String studentId,
            @Path("user_id") String userId
    );



}

