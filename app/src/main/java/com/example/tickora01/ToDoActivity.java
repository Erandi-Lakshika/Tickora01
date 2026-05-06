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
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class ToDoActivity extends AppCompatActivity {

    // ✅ Task class
    public static class Task {
        String name;
        boolean isDone;

        Task(String name, boolean isDone) {
            this.name = name;
            this.isDone = isDone;
        }
    }

    private ArrayList<Task> taskList;
    private TaskAdapter adapter;

    // ✅ FIXED: make it PUBLIC
    public int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_to_do);

        ListView listView = findViewById(R.id.listViewTasks);
        FloatingActionButton btnAdd = findViewById(R.id.btnAddTask);
        FloatingActionButton btnDelete = findViewById(R.id.btnDelete);

        SharedPreferences prefs = getSharedPreferences("TASKS", MODE_PRIVATE);

        // 🔻 LOAD TASKS
        String saved = prefs.getString("task_list", "");

        taskList = new ArrayList<>();

        if (saved != null && !saved.isEmpty()) {
            String[] items = saved.split("\\|\\|");

            for (String item : items) {
                String[] parts = item.split("##");
                if (parts.length == 2) {
                    taskList.add(new Task(parts[0], Boolean.parseBoolean(parts[1])));
                }
            }
        }

        adapter = new TaskAdapter(this, taskList);
        listView.setAdapter(adapter);

        // 🔻 Bottom Navigation
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setSelectedItemId(R.id.nav_todo);

        bottomNav.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_todo) {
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
                startActivity(new Intent(this, DevInfoActivity.class));
                finish();
                return true;
            }

            return false;
        });

        // ➕ Add Task
        btnAdd.setOnClickListener(v -> {

            LayoutInflater inflater = getLayoutInflater();
            View view = inflater.inflate(R.layout.dialog_add_task, null);

            EditText input = view.findViewById(R.id.editTask);
            Button btnCancel = view.findViewById(R.id.btnCancel);
            Button btnOk = view.findViewById(R.id.btnOk);

            AlertDialog dialog = new AlertDialog.Builder(this)
                    .setView(view)
                    .create();

            dialog.show();

            btnCancel.setOnClickListener(v1 -> dialog.dismiss());

            btnOk.setOnClickListener(v12 -> {
                String task = input.getText().toString().trim();

                if (!task.isEmpty()) {
                    taskList.add(new Task(task, false));
                    saveTasks(prefs);
                    adapter.notifyDataSetChanged();
                    dialog.dismiss();
                }
            });
        });

        // 👆 Select Task
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            selectedPosition = position;
            adapter.notifyDataSetChanged();
            return true;
        });

        // 🗑 Delete Task
        btnDelete.setOnClickListener(v -> {
            if (selectedPosition >= 0 && selectedPosition < taskList.size()) {

                taskList.remove(selectedPosition);
                selectedPosition = -1;
                saveTasks(prefs);
                adapter.notifyDataSetChanged();

                Toast.makeText(this, "Task deleted", Toast.LENGTH_SHORT).show();

            } else {
                Toast.makeText(this, "Long press a task first", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // 💾 SAVE FUNCTION
    private void saveTasks(SharedPreferences prefs) {

        StringBuilder data = new StringBuilder();

        for (Task task : taskList) {
            data.append(task.name)
                    .append("##")
                    .append(task.isDone)
                    .append("||");
        }

        prefs.edit().putString("task_list", data.toString()).apply();
    }
}