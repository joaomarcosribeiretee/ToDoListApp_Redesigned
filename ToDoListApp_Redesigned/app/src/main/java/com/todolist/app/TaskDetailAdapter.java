package com.todolist.app;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TaskDetailAdapter extends RecyclerView.Adapter<TaskDetailAdapter.TaskDetailViewHolder> {
    private List<Task> taskList;
    private DatabaseHelper dbHelper;
    private TaskDetailActivity activity;
    private int expandedPosition = -1;

    public TaskDetailAdapter(List<Task> taskList, DatabaseHelper dbHelper, TaskDetailActivity activity) {
        this.taskList = taskList;
        this.dbHelper = dbHelper;
        this.activity = activity;
    }

    @NonNull
    @Override
    public TaskDetailViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task_detail, parent, false);
        return new TaskDetailViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskDetailViewHolder holder, int position) {
        Task task = taskList.get(position);
        holder.bind(task, position);
    }

    @Override
    public int getItemCount() {
        return taskList != null ? taskList.size() : 0;
    }

    public void updateTasks(List<Task> newTaskList) {
        this.taskList = newTaskList;
        expandedPosition = -1;
        notifyDataSetChanged();
    }

    class TaskDetailViewHolder extends RecyclerView.ViewHolder {
        private TextView tvDetailTaskTitle, tvDetailTaskStatus;
        private TextView tvDetailDescription, tvDetailDate;
        private LinearLayout llExpandableDetails;
        private Button btnEditTask;

        public TaskDetailViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDetailTaskTitle = itemView.findViewById(R.id.tvDetailTaskTitle);
            tvDetailTaskStatus = itemView.findViewById(R.id.tvDetailTaskStatus);
            tvDetailDescription = itemView.findViewById(R.id.tvDetailDescription);
            tvDetailDate = itemView.findViewById(R.id.tvDetailDate);
            llExpandableDetails = itemView.findViewById(R.id.llExpandableDetails);
            btnEditTask = itemView.findViewById(R.id.btnEditTask);

            // Toggle expand/collapse ao clicar no card
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        if (expandedPosition == position) {
                            // Collapse
                            expandedPosition = -1;
                            notifyItemChanged(position);
                        } else {
                            // Expand
                            int oldExpanded = expandedPosition;
                            expandedPosition = position;
                            if (oldExpanded != -1) {
                                notifyItemChanged(oldExpanded);
                            }
                            notifyItemChanged(position);
                        }
                    }
                }
            });

            btnEditTask.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        Task task = taskList.get(position);
                        Intent intent = new Intent(activity, EditTaskActivity.class);
                        intent.putExtra("task_id", task.getId());
                        activity.startActivity(intent);
                    }
                }
            });
        }

        public void bind(Task task, int position) {
            tvDetailTaskTitle.setText(task.getTitle());
            tvDetailDescription.setText(task.getDescription() != null && !task.getDescription().isEmpty() 
                    ? task.getDescription() : "Sem descrição");
            tvDetailDate.setText(task.getDate() != null && !task.getDate().isEmpty() 
                    ? task.getDate() : "Sem data");

            if (task.isCompleted()) {
                tvDetailTaskStatus.setText("Concluída");
                tvDetailTaskStatus.setTextColor(0xFF4CAF50);
                tvDetailTaskStatus.setBackgroundColor(0xFFC8E6C9);
            } else {
                tvDetailTaskStatus.setText("Pendente");
                tvDetailTaskStatus.setTextColor(0xFFFF9800);
                tvDetailTaskStatus.setBackgroundColor(0xFFFFF3E0);
            }

            // Expandir ou colapsar
            boolean isExpanded = expandedPosition == position;
            llExpandableDetails.setVisibility(isExpanded ? View.VISIBLE : View.GONE);
        }
    }
}

