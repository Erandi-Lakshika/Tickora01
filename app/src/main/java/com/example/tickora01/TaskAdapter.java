package com.example.tickora01;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import java.util.ArrayList;

public class TaskAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<ToDoActivity.Task> list;

    public TaskAdapter(Context context, ArrayList<ToDoActivity.Task> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View view = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);

        TextView text = view.findViewById(R.id.textTask);
        ImageView check = view.findViewById(R.id.checkIcon);

        ToDoActivity.Task task = list.get(position);
        text.setText(task.name);

        // ✔ Show check
        if (task.isDone) {
            check.setVisibility(View.VISIBLE);
        } else {
            check.setVisibility(View.GONE);
        }

        // 🔁 Toggle done
        view.setOnClickListener(v -> {

            ToDoActivity activity = (ToDoActivity) context;

            if (activity.selectedPosition == position) {
                activity.selectedPosition = -1;
            } else {
                task.isDone = !task.isDone;
            }

            notifyDataSetChanged();
        });

        // ⭐ Highlight selected item
        ToDoActivity activity = (ToDoActivity) context;

        if (position == activity.selectedPosition) {
            view.setBackgroundColor(0xFFE0E0E0);
        } else {
            view.setBackgroundResource(R.drawable.task_bg);
        }

        return view;
    }
}