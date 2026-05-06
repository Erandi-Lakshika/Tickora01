package com.example.tickora01;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DevInfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dev_info);

        Button exitBtn = findViewById(R.id.btnExit);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // 🔻 Exit button (go back)
        exitBtn.setOnClickListener(v -> {
            finish();
        });

        // 🔻 Bottom Navigation
        bottomNav.setSelectedItemId(R.id.nav_dev);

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
                startActivity(new Intent(this, EditInfoActivity.class));
                finish();
                return true;

            } else if (item.getItemId() == R.id.nav_dev) {
                return true;
            }

            return false;
        });
    }
}