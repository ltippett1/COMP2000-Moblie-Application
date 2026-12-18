package com.example.comp2000_moblieapplication.session;

import android.content.Context;
import android.content.SharedPreferences;
public class SessionManager {

    private static final String PREF_NAME = "UserSession";
    private static final String KEY_ROLE = "userRole";

    private final SharedPreferences preferences;

    public SessionManager(Context context) {
        preferences = context.getSharedPreferences(
                PREF_NAME,
                Context.MODE_PRIVATE
        );
    }

    public void saveRole(String role) {
        preferences.edit()
                .putString(KEY_ROLE, role)
                .apply();
    }

    //Get the saved role
    public String getRole() {
        return preferences.getString(KEY_ROLE, null);
    }

    //Check whether the selected role is a manager
    public boolean isManager() {
        return "Manager".equalsIgnoreCase(getRole());
    }

    //Clear the session when the user logs out
    public void logout() {
        preferences.edit().clear().apply();
    }
}
