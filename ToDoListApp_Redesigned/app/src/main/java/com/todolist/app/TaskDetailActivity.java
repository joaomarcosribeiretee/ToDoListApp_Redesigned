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

public class TaskDetailActivity extends AppCompatActivity {

    private Button btnBackToMain;
    private RecyclerView recyclerViewTaskDetails;
    private LinearLayout llEmptyMessage;
    private TaskDetailAdapter taskDetailAdapter;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_task_detail);

        View rootView = findViewById(android.R.id.content);
        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnBackToMain = findViewById(R.id.btnBackToMain);
        recyclerViewTaskDetails = findViewById(R.id.recyclerViewTaskDetails);
        llEmptyMessage = findViewById(R.id.llEmptyMessage);

        dbHelper = new DatabaseHelper(this);

        recyclerViewTaskDetails.setLayoutManager(new LinearLayoutManager(this));
        taskDetailAdapter = new TaskDetailAdapter(null, dbHelper, this);
        recyclerViewTaskDetails.setAdapter(taskDetailAdapter);

        btnBackToMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(TaskDetailActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });

        loadTasks();
    }

    public void refreshTasks() {
        loadTasks();
    }

    private void loadTasks() {
        List<Task> tasks = dbHelper.getAllTasks();
        if (tasks.isEmpty()) {
            recyclerViewTaskDetails.setVisibility(View.GONE);
            llEmptyMessage.setVisibility(View.VISIBLE);
        } else {
            recyclerViewTaskDetails.setVisibility(View.VISIBLE);
            llEmptyMessage.setVisibility(View.GONE);
            taskDetailAdapter.updateTasks(tasks);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTasks();
    }
}