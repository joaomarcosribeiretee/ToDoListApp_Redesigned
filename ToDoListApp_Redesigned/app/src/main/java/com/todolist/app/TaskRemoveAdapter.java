package com.todolist.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TaskRemoveAdapter extends RecyclerView.Adapter<TaskRemoveAdapter.TaskViewHolder> {
    private List<Task> taskList;
    private DatabaseHelper dbHelper;
    private RemoveActivity activity;

    public TaskRemoveAdapter(List<Task> taskList, DatabaseHelper dbHelper, RemoveActivity activity) {
        this.taskList = taskList;
        this.dbHelper = dbHelper;
        this.activity = activity;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task_remove, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);
        holder.bind(task);
    }

    @Override
    public int getItemCount() {
        return taskList != null ? taskList.size() : 0;
    }

    public void updateTasks(List<Task> newTaskList) {
        this.taskList = newTaskList;
        notifyDataSetChanged();
    }

    class TaskViewHolder extends RecyclerView.ViewHolder {
        private TextView tvTaskTitle, tvTaskDescription, tvTaskDate, tvTaskStatus;
        private Button btnRemoveTask;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTaskTitle = itemView.findViewById(R.id.tvTaskTitle);
            tvTaskDescription = itemView.findViewById(R.id.tvTaskDescription);
            tvTaskDate = itemView.findViewById(R.id.tvTaskDate);
            tvTaskStatus = itemView.findViewById(R.id.tvTaskStatus);
            btnRemoveTask = itemView.findViewById(R.id.btnRemoveTask);

            btnRemoveTask.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        Task task = taskList.get(position);
                        int result = dbHelper.deleteTask(task.getId());
                        if (result > 0) {
                            Toast.makeText(activity, "Tarefa removida com sucesso!", Toast.LENGTH_SHORT).show();
                            activity.refreshTasks();
                        } else {
                            Toast.makeText(activity, "Erro ao remover tarefa", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            });
        }

        public void bind(Task task) {
            tvTaskTitle.setText(task.getTitle());
            tvTaskDescription.setText(task.getDescription() != null && !task.getDescription().isEmpty() 
                    ? task.getDescription() : "Sem descrição");
            tvTaskDate.setText(task.getDate() != null && !task.getDate().isEmpty() 
                    ? task.getDate() : "Sem data");

            if (task.isCompleted()) {
                tvTaskStatus.setText("Concluída");
                tvTaskStatus.setTextColor(0xFF4CAF50);
                tvTaskStatus.setBackgroundColor(0xFFC8E6C9);
            } else {
                tvTaskStatus.setText("Pendente");
                tvTaskStatus.setTextColor(0xFFFF9800);
                tvTaskStatus.setBackgroundColor(0xFFFFF3E0);
            }
        }
    }
}

