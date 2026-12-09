package com.cs360.mycs360application_connerlatimer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.cs360.mycs360application_connerlatimer.viewmodel.LoginViewModel;

// Entry screen handling user login and navigation to account registration
public class MainActivity extends AppCompatActivity {
    private EditText usernameField, passwordField;
    private LoginViewModel loginViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Binds UI input fields and action buttons
        usernameField = findViewById(R.id.username);
        passwordField = findViewById(R.id.password);
        Button loginBtn = findViewById(R.id.loginBtn);
        Button signUpBtn = findViewById(R.id.signUpBtn);

        // Initialize LoginViewModel to manage authentication state
        loginViewModel = new ViewModelProvider(this).get(LoginViewModel.class);

        // Display authentication status and error feedback as Toast messages
        loginViewModel.toastMessage.observe(this, msg ->
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        );
        // Navigate to the inventory screen upon sucessful user login
        loginViewModel.loginSuccessUser.observe(this, user -> {
            Intent intent = new Intent(MainActivity.this, ItemDatabaseActivity.class);
            intent.putExtra("LOGGED_IN_USER", user);
            startActivity(intent);
            finish();
        });
        // Submits entered credentials to ViewModel for verification
        loginBtn.setOnClickListener(v -> loginViewModel.authenticateUser(
                usernameField.getText().toString(),
                passwordField.getText().toString()
        ));
        // Open the SignUpActivity screen for new account creation
        signUpBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SignUpActivity.class))
        );
    }
}
