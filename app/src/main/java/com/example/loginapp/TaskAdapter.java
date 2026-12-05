package com.example.loginapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class TaskAdapter extends ArrayAdapter<Task> {

    public TaskAdapter(Context context, ArrayList<Task> tasks) {
        super(context, 0, tasks);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_task, parent, false);
        }

        Task task = getItem(position);

        TextView title = convertView.findViewById(R.id.tvTaskTitle);
        TextView description = convertView.findViewById(R.id.tvTaskDescription);
        TextView status = convertView.findViewById(R.id.tvTaskStatus);
        android.widget.ImageButton menuButton =
                convertView.findViewById(R.id.btnTaskMenu);

        title.setText(task.getTitle());
        description.setText(task.getDescription());
        status.setText(task.getStatus());
        menuButton.setOnClickListener(v -> {

            android.widget.PopupMenu popup =
                    new android.widget.PopupMenu(getContext(), menuButton);

            popup.getMenu().add("View Details");
            popup.getMenu().add("Mark as Completed");
            popup.getMenu().add("Delete Task");

            popup.setOnMenuItemClickListener(item -> {

                String option = item.getTitle().toString();

                if (option.equals("View Details")) {

                    new androidx.appcompat.app.AlertDialog.Builder(getContext())
                            .setTitle(task.getTitle())
                            .setMessage(task.getDescription() +
                                    "\nStatus: " + task.getStatus())
                            .setPositiveButton("OK", null)
                            .show();

                } else if (option.equals("Mark as Completed")) {

                    task.setStatus("Completed");
                    notifyDataSetChanged();

                } else if (option.equals("Delete Task")) {

                    remove(task);
                    notifyDataSetChanged();

                }

                return true;
            });

            popup.show();
        });

        return convertView;
    }
}