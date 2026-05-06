package com.example.tickora01;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class UserInfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_info);

        TextView txtUsername = findViewById(R.id.txtUsername);
        TextView txtEmail = findViewById(R.id.txtEmail);
        Button btnEdit = findViewById(R.id.btnEdit);
        Button btnSignOut = findViewById(R.id.btnSignOut);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // ✅ LOAD USER DATA
        SharedPreferences prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE);

        String username = prefs.getString("username", "");
        String email = prefs.getString("email", "");

        txtUsername.setText("Username: " + username);
        txtEmail.setText("Email: " + email);

        // 🔻 EDIT BUTTON
        btnEdit.setOnClickListener(v ->
                startActivity(new Intent(this, EditInfoActivity.class))
        );

        // 🔻 SIGN OUT (CUSTOM POPUP)
        btnSignOut.setOnClickListener(v -> {

            try {
                LayoutInflater inflater = getLayoutInflater();
                View view = inflater.inflate(R.layout.dialog_sign_out, null);

                Button btnOk = view.findViewById(R.id.btnOk);
                Button btnCancel = view.findViewById(R.id.btnCancel);

                AlertDialog dialog = new AlertDialog.Builder(this)
                        .setView(view)
                        .create();

                dialog.show();

                if (dialog.getWindow() != null) {
                    dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
                }

                btnCancel.setOnClickListener(v1 -> dialog.dismiss());

                btnOk.setOnClickListener(v12 -> {

                    Toast.makeText(this, "Logging out...", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();

                    // ✅ CLEAR SESSION
                    SharedPreferences session = getSharedPreferences("SESSION", MODE_PRIVATE);
                    session.edit().clear().apply();

                    startActivity(new Intent(this, LoginActivity.class));
                    finish();
                });

            } catch (Exception e) {
                Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });

        // 🔻 BOTTOM NAVIGATION
        bottomNav.setSelectedItemId(R.id.nav_user);

        bottomNav.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_todo) {
                startActivity(new Intent(this, ToDoActivity.class));
                finish();
                return true;

            } else if (item.getItemId() == R.id.nav_user) {
                return true;

            } else if (item.getItemId() == R.id.nav_edit) {
                startActivity(new Intent(this, EditInfoActivity.class));
                finish();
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