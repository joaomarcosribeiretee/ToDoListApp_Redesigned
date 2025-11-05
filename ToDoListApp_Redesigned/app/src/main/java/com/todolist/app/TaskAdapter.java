package com.todolist.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {
    private List<Task> taskList;
    private OnTaskClickListener listener;
    private DatabaseHelper dbHelper;
    private ViewTasksActivity activity;

    public interface OnTaskClickListener {
        void onTaskClick(Task task);
    }

    public TaskAdapter(List<Task> taskList, OnTaskClickListener listener, DatabaseHelper dbHelper, ViewTasksActivity activity) {
        this.taskList = taskList;
        this.listener = listener;
        this.dbHelper = dbHelper;
        this.activity = activity;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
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
        private TextView tvTaskTitle, tvTaskDate;
        private CheckBox checkboxCompleted;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTaskTitle = itemView.findViewById(R.id.tvTaskTitle);
            tvTaskDate = itemView.findViewById(R.id.tvTaskDate);
            checkboxCompleted = itemView.findViewById(R.id.checkboxCompleted);

            checkboxCompleted.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        Task task = taskList.get(position);
                        int result = dbHelper.toggleTaskCompletion(task.getId(), isChecked);
                        if (result > 0) {
                            task.setCompleted(isChecked);
                            activity.refreshTasks();
                            Toast.makeText(activity, 
                                isChecked ? "Tarefa marcada como concluída!" : "Tarefa marcada como pendente!", 
                                Toast.LENGTH_SHORT).show();
                        } else {
                            // Reverter o checkbox se falhar
                            checkboxCompleted.setChecked(!isChecked);
                            Toast.makeText(activity, "Erro ao alterar status da tarefa", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            });
        }

        public void bind(Task task) {
            tvTaskTitle.setText(task.getTitle());
            tvTaskDate.setText(task.getDate() != null && !task.getDate().isEmpty() 
                    ? task.getDate() : "Sem data");
            // Remover listener temporariamente para evitar chamadas durante o bind
            checkboxCompleted.setOnCheckedChangeListener(null);
            checkboxCompleted.setChecked(task.isCompleted());
            // Restaurar listener
            checkboxCompleted.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        Task task = taskList.get(position);
                        int result = dbHelper.toggleTaskCompletion(task.getId(), isChecked);
                        if (result > 0) {
                            task.setCompleted(isChecked);
                            activity.refreshTasks();
                            Toast.makeText(activity, 
                                isChecked ? "Tarefa marcada como concluída!" : "Tarefa marcada como pendente!", 
                                Toast.LENGTH_SHORT).show();
                        } else {
                            checkboxCompleted.setChecked(!isChecked);
                            Toast.makeText(activity, "Erro ao alterar status da tarefa", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            });
        }
    }
}

