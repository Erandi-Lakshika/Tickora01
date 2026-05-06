package com.example.tickora01;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SignUpActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        EditText username = findViewById(R.id.editTextUsername);
        EditText email = findViewById(R.id.editTextEmail);
        EditText password = findViewById(R.id.editTextPassword);
        EditText confirmPassword = findViewById(R.id.editTextConfirmPassword);
        Button signUpBtn = findViewById(R.id.btnSignUp);
        TextView loginText = findViewById(R.id.textLogin);

        signUpBtn.setOnClickListener(v -> {

            String user = username.getText().toString().trim();
            String userEmail = email.getText().toString().trim();
            String pass = password.getText().toString().trim();
            String confirm = confirmPassword.getText().toString().trim();

            SharedPreferences prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE);
            String savedUser = prefs.getString("username", null);

            // 🔻 VALIDATION
            if (user.isEmpty()) {
                username.setError("Enter username");

            } else if (userEmail.isEmpty()) {
                email.setError("Enter email");

            } else if (!Patterns.EMAIL_ADDRESS.matcher(userEmail).matches()) {
                email.setError("Invalid email");

            } else if (pass.isEmpty()) {
                password.setError("Enter password");

            } else if (confirm.isEmpty()) {
                confirmPassword.setError("Confirm password");

            } else if (!pass.equals(confirm)) {
                confirmPassword.setError("Passwords do not match");

            } else if (savedUser != null) {

                Toast.makeText(this, "User already exists. Please login.", Toast.LENGTH_SHORT).show();

            } else {
                // ✅ SAVE USER
                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("username", user);
                editor.putString("email", userEmail);
                editor.putString("password", pass);
                editor.apply();

                Toast.makeText(this, "Account Created", Toast.LENGTH_SHORT).show();

                startActivity(new Intent(this, LoginActivity.class));
                finish();
            }
        });

        // 🔹 Go to Login
        loginText.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}