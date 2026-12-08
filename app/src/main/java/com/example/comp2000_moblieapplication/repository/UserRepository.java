package com.example.comp2000_moblieapplication.repository;

import com.example.comp2000_moblieapplication.api.ApiClient;
import com.example.comp2000_moblieapplication.api.ApiService;
public class UserRepository {

    private ApiService apiService;

    public UserRepository() {
        apiService =
                ApiClient
                        .getClient()
                        .create(ApiService.class);
    }

    public ApiService getApiService() {
        return apiService;
    }
}
