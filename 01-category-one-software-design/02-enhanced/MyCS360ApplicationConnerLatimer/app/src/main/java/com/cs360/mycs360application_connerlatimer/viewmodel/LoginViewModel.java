package com.cs360.mycs360application_connerlatimer.viewmodel;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

// ViewModel responsible for handling user login validation and authentication state.
public class LoginViewModel extends AndroidViewModel {
    // Local storage refeence for saved user credentials
    private final SharedPreferences userPrefs;
    // Emits the authenicated username upon successful Login to trigger UI navigation
    private final MutableLiveData<String> _loginSuccessUser = new MutableLiveData<>();
    public final LiveData<String> loginSuccessUser = _loginSuccessUser;
    // Emits feedback messages to display as Toast notifications in the UI
    private final MutableLiveData<String> _toastMessage = new MutableLiveData<>();
    public final LiveData<String> toastMessage = _toastMessage;

    // Initializes the ViewModel and opens the private "UserPrefs" SharedPreferences file.
    public LoginViewModel(@NonNull Application application) {
        super(application);
        this.userPrefs = application.getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
    }

    // Validates input fields and checks the entered credentials against SharedPreferences.
    public void authenticateUser(String username, String password) {
        String cleanUser = username.trim();
        // Ensures neither the username or password field is empty/blank
        if (cleanUser.isEmpty() || password.isEmpty()) {
            _toastMessage.setValue("Please fill out all credential forms.");
            return;
        }
        // Look up the stored password for the entered username
        String savedPassword = userPrefs.getString(cleanUser, null);
        if (savedPassword == null) {
            _toastMessage.setValue("Username does not match or does not exist");
        } else if (savedPassword.equals(password)) {
            _toastMessage.setValue("Login Successful!");
            _loginSuccessUser.setValue(cleanUser); // This will tell the UI to proceed to the main menu screen
        } else {
            _toastMessage.setValue("Incorrect Password entered");
        }
    }
}
