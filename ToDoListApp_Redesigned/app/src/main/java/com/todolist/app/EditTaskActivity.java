package com.todolist.app;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class EditTaskActivity extends AppCompatActivity {

    private Button btnSaveTask, btnBackToMain, btnToggleComplete;
    private EditText etDetailTitle, etDetailDescription, etDetailDate;
    private TextView tvDetailStatus;
    private DatabaseHelper dbHelper;
    private Task currentTask;
    private Calendar calendar;
    private SimpleDateFormat dateFormatter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_task);

        View rootView = findViewById(android.R.id.content);
        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnBackToMain = findViewById(R.id.btnBackToMain);
        btnSaveTask = findViewById(R.id.btnUpdateTask);
        btnToggleComplete = findViewById(R.id.btnToggleComplete);
        etDetailTitle = findViewById(R.id.etDetailTitle);
        etDetailDescription = findViewById(R.id.etDetailDescription);
        etDetailDate = findViewById(R.id.etDetailDate);
        tvDetailStatus = findViewById(R.id.tvDetailStatus);

        dbHelper = new DatabaseHelper(this);

        // Configurar DatePicker
        calendar = Calendar.getInstance();
        dateFormatter = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        
        // Tornar o campo de data apenas clicável (não editável)
        etDetailDate.setFocusable(false);
        etDetailDate.setClickable(true);
        
        etDetailDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        int taskId = getIntent().getIntExtra("task_id", -1);
        if (taskId != -1) {
            currentTask = dbHelper.getTask(taskId);
            if (currentTask != null) {
                loadTaskDetails();
            }
        }

        btnSaveTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentTask != null) {
                    updateTask();
                }
            }
        });

        btnToggleComplete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentTask != null) {
                    toggleTaskCompletion();
                }
            }
        });

        btnBackToMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(EditTaskActivity.this, TaskDetailActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void loadTaskDetails() {
        if (currentTask != null) {
            etDetailTitle.setText(currentTask.getTitle());
            etDetailDescription.setText(currentTask.getDescription());
            etDetailDate.setText(currentTask.getDate());
            updateStatusDisplay();
        }
    }

    private void updateStatusDisplay() {
        if (currentTask.isCompleted()) {
            tvDetailStatus.setText("Concluída");
            tvDetailStatus.setTextColor(Color.parseColor("#4CAF50"));
            tvDetailStatus.setBackgroundColor(Color.parseColor("#C8E6C9"));
            btnToggleComplete.setText("Marcar como Pendente");
            btnToggleComplete.setBackgroundTintList(ContextCompat.getColorStateList(this, android.R.color.holo_orange_dark));
        } else {
            tvDetailStatus.setText("Pendente");
            tvDetailStatus.setTextColor(Color.parseColor("#FF9800"));
            tvDetailStatus.setBackgroundColor(Color.parseColor("#FFF3E0"));
            btnToggleComplete.setText("Marcar como Concluída");
            btnToggleComplete.setBackgroundTintList(ContextCompat.getColorStateList(this, android.R.color.holo_green_dark));
        }
    }

    private void updateTask() {
        String title = etDetailTitle.getText().toString().trim();
        String description = etDetailDescription.getText().toString().trim();
        String date = etDetailDate.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "Por favor, insira um título", Toast.LENGTH_SHORT).show();
            return;
        }

        currentTask.setTitle(title);
        currentTask.setDescription(description);
        currentTask.setDate(date);

        int result = dbHelper.updateTask(currentTask);
        if (result > 0) {
            Toast.makeText(this, "Tarefa atualizada com sucesso!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(EditTaskActivity.this, TaskDetailActivity.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Erro ao atualizar tarefa", Toast.LENGTH_SHORT).show();
        }
    }

    private void toggleTaskCompletion() {
        boolean newStatus = !currentTask.isCompleted();
        int result = dbHelper.toggleTaskCompletion(currentTask.getId(), newStatus);
        if (result > 0) {
            currentTask.setCompleted(newStatus);
            updateStatusDisplay();
            Toast.makeText(this, 
                newStatus ? "Tarefa marcada como concluída!" : "Tarefa marcada como pendente!", 
                Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Erro ao alterar status da tarefa", Toast.LENGTH_SHORT).show();
        }
    }

    private void showDatePicker() {
        String currentDate = etDetailDate.getText().toString();
        if (currentDate != null && !currentDate.isEmpty()) {
            try {
                calendar.setTime(dateFormatter.parse(currentDate));
            } catch (Exception e) {
                calendar = Calendar.getInstance();
            }
        }
        
        DatePickerDialog datePickerDialog = new DatePickerDialog(
            this,
            (view, year, monthOfYear, dayOfMonth) -> {
                calendar.set(Calendar.YEAR, year);
                calendar.set(Calendar.MONTH, monthOfYear);
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                etDetailDate.setText(dateFormatter.format(calendar.getTime()));
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }
}

