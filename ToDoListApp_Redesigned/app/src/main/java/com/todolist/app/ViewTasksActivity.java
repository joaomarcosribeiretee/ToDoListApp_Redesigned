package com.todolist.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ViewTasksActivity extends AppCompatActivity {

    private Button btnBackToMain;
    private RecyclerView recyclerViewTasks;
    private LinearLayout llEmptyMessage;
    private TaskAdapter taskAdapter;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_tasks);

        View rootView = findViewById(android.R.id.content);
        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnBackToMain = findViewById(R.id.btnBackToMain);
        recyclerViewTasks = findViewById(R.id.recyclerViewTasks);
        llEmptyMessage = findViewById(R.id.llEmptyMessage);

        dbHelper = new DatabaseHelper(this);

        recyclerViewTasks.setLayoutManager(new LinearLayoutManager(this));
        taskAdapter = new TaskAdapter(null, null, dbHelper, this);
        recyclerViewTasks.setAdapter(taskAdapter);

        btnBackToMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ViewTasksActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });

        loadTasks();
    }

    private void loadTasks() {
        List<Task> tasks = dbHelper.getAllTasks();
        if (tasks.isEmpty()) {
            recyclerViewTasks.setVisibility(View.GONE);
            llEmptyMessage.setVisibility(View.VISIBLE);
        } else {
            recyclerViewTasks.setVisibility(View.VISIBLE);
            llEmptyMessage.setVisibility(View.GONE);
            taskAdapter.updateTasks(tasks);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTasks();
    }

    public void refreshTasks() {
        loadTasks();
    }
}