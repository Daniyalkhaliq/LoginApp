package com.example.loginapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;

public class TasksActivity extends AppCompatActivity {

    ListView taskList;
    Button btnAddTask;
    TabLayout taskTabs;
    DrawerLayout drawerLayout;
    NavigationView navigationView;

    ArrayList<Task> taskArrayList;
    ArrayList<Task> displayedTasks;
    TaskAdapter adapter;

    String selectedTab = "All";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tasks);

        taskList = findViewById(R.id.taskList);
        btnAddTask = findViewById(R.id.btnAddTask);
        taskTabs = findViewById(R.id.taskTabs);
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        findViewById(R.id.btnDrawer).setOnClickListener(v -> {
            drawerLayout.openDrawer(android.view.Gravity.START);
        });
        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                finish();

            } else if (id == R.id.nav_tasks) {
                drawerLayout.closeDrawers();

            } else if (id == R.id.nav_profile) {
                startActivity(new android.content.Intent(
                        TasksActivity.this, ProfileActivity.class));

            } else if (id == R.id.nav_logout) {
                android.content.Intent intent =
                        new android.content.Intent(TasksActivity.this, MainActivity.class);

                intent.setFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK |
                        android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK);

                startActivity(intent);
                finish();
            }

            drawerLayout.closeDrawers();
            return true;
        });

        taskArrayList = new ArrayList<>();

        taskArrayList.add(new Task("Complete Assignment",
                "Finish Android Assignment 3", "Pending"));

        taskArrayList.add(new Task("Study Java",
                "Revise Java programming concepts", "Completed"));

        taskArrayList.add(new Task("Prepare Report",
                "Prepare the assignment report", "Pending"));

        displayedTasks = new ArrayList<>();

        displayedTasks.addAll(taskArrayList);

        adapter = new TaskAdapter(this, displayedTasks);
        taskList.setAdapter(adapter);

        registerForContextMenu(taskList);
        taskTabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {

            @Override
            public void onTabSelected(TabLayout.Tab tab) {

                if (tab.getPosition() == 0) {
                    filterTasks("All");
                } else if (tab.getPosition() == 1) {
                    filterTasks("Pending");
                } else if (tab.getPosition() == 2) {
                    filterTasks("Completed");
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });

        btnAddTask.setOnClickListener(v -> {

            android.widget.EditText input = new android.widget.EditText(this);
            input.setHint("Enter task name");

            new androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Add New Task")
                    .setView(input)
                    .setPositiveButton("Add", (dialog, which) -> {

                        String taskName = input.getText().toString().trim();

                        if (!taskName.isEmpty()) {

                            taskArrayList.add(new Task(
                                    taskName,
                                    "No description",
                                    "Pending"
                            ));

                            filterTasks(selectedTab);

                            adapter.notifyDataSetChanged();

                            Toast.makeText(this, "Task Added Successfully",
                                    Toast.LENGTH_SHORT).show();

                        } else {
                            Toast.makeText(this, "Please enter a task name",
                                    Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }
    @Override
    public void onCreateContextMenu(android.view.ContextMenu menu,
                                    android.view.View v,
                                    android.view.ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("Task Options");

        menu.add(0, 1, 0, "Edit Task");
        menu.add(0, 2, 1, "Delete Task");
    }

    @Override
    public boolean onContextItemSelected(android.view.MenuItem item) {

        android.widget.AdapterView.AdapterContextMenuInfo info =
                (android.widget.AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        int position = info.position;

        Task selectedTask = displayedTasks.get(position);

        if (item.getItemId() == 1) {

            android.widget.EditText input = new android.widget.EditText(this);
            input.setText(selectedTask.getTitle());

            new androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Edit Task")
                    .setView(input)
                    .setPositiveButton("Update", (dialog, which) -> {

                        String newTitle = input.getText().toString().trim();

                        if (!newTitle.isEmpty()) {
                            selectedTask.setTitle(newTitle);
                            adapter.notifyDataSetChanged();

                            Toast.makeText(this, "Task Updated",
                                    Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .show();

            return true;

        } else if (item.getItemId() == 2) {

            taskArrayList.remove(position);
            adapter.notifyDataSetChanged();

            Toast.makeText(this, "Task Deleted",
                    Toast.LENGTH_SHORT).show();

            return true;
        }

        return super.onContextItemSelected(item);
    }
    private void filterTasks(String status) {

        selectedTab = status;

        displayedTasks.clear();

        for (Task task : taskArrayList) {

            if (status.equals("All")) {
                displayedTasks.add(task);
            } else if (task.getStatus().equals(status)) {
                displayedTasks.add(task);
            }
        }

        adapter.notifyDataSetChanged();
    }
}