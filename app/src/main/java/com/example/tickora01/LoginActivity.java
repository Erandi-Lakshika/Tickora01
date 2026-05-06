package com.example.tickora01;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ✅ AUTO LOGIN
        SharedPreferences session = getSharedPreferences("SESSION", MODE_PRIVATE);

        if (session.getBoolean("logged_in", false)) {
            startActivity(new Intent(this, ToDoActivity.class));
            finish();
        }

        setContentView(R.layout.activity_login);

        EditText input = findViewById(R.id.editTextUsername);
        EditText password = findViewById(R.id.editTextPassword);
        Button loginBtn = findViewById(R.id.btnLogin);
        TextView signUp = findViewById(R.id.textSignUp);

        loginBtn.setOnClickListener(v -> {

            String userInput = input.getText().toString().trim();
            String pass = password.getText().toString().trim();

            SharedPreferences prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE);
            String savedUser = prefs.getString("username", null);
            String savedEmail = prefs.getString("email", null);
            String savedPass = prefs.getString("password", null);

            if (userInput.isEmpty()) {
                input.setError("Enter username or email");

            } else if (pass.isEmpty()) {
                password.setError("Enter password");

            } else if (savedUser == null || savedPass == null) {

                Toast.makeText(this, "No account found. Please sign up.", Toast.LENGTH_SHORT).show();

            } else if ((userInput.equals(savedUser) || userInput.equals(savedEmail)) && pass.equals(savedPass)) {

                session.edit().putBoolean("logged_in", true).apply();

                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();

                startActivity(new Intent(this, ToDoActivity.class));
                finish();

            } else {
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
            }
        });

        signUp.setOnClickListener(v -> {
            startActivity(new Intent(this, SignUpActivity.class));
        });
    }
}