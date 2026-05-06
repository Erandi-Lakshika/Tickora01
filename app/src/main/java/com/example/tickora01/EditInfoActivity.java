package com.example.tickora01;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class EditInfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_info);

        EditText editUsername = findViewById(R.id.editUsername);
        EditText editEmail = findViewById(R.id.editEmail);
        Button btnSave = findViewById(R.id.btnSave);
        Button btnCancel = findViewById(R.id.btnCancel);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        SharedPreferences prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE);

        // ✅ LOAD DATA
        editUsername.setText(prefs.getString("username", ""));
        editEmail.setText(prefs.getString("email", ""));

        // 💾 SAVE BUTTON
        btnSave.setOnClickListener(v -> {

            String user = editUsername.getText().toString().trim();
            String email = editEmail.getText().toString().trim();

            if (user.isEmpty()) {
                editUsername.setError("Enter username");

            } else if (email.isEmpty()) {
                editEmail.setError("Enter email");

            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                editEmail.setError("Invalid email");

            } else {

                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("username", user);
                editor.putString("email", email);
                editor.apply();

                Toast.makeText(this, "Saved successfully", Toast.LENGTH_SHORT).show();

                // ✅ GO BACK TO USER SCREEN
                startActivity(new Intent(this, UserInfoActivity.class));
                finish();
            }
        });

        // ❌ CANCEL BUTTON
        btnCancel.setOnClickListener(v -> finish());

        // 🔻 BOTTOM NAVIGATION
        bottomNav.setSelectedItemId(R.id.nav_edit);

        bottomNav.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_todo) {
                startActivity(new Intent(this, ToDoActivity.class));
                finish();
                return true;

            } else if (item.getItemId() == R.id.nav_user) {
                startActivity(new Intent(this, UserInfoActivity.class));
                finish();
                return true;

            } else if (item.getItemId() == R.id.nav_edit) {
                return true;

            } else if (item.getItemId() == R.id.nav_dev) {
                startActivity(new Intent(this, DevInfoActivity.class));
                finish();
                return true;
            }

            return false;
        });
    }
}