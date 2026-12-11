package com.example.banacia_myapplication.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.banacia_myapplication.R;
import com.example.banacia_myapplication.models.TaskModel;

import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    public interface OnTaskActionListener {
        void onStatusUpdate(TaskModel task, String newStatus);
        void onTaskDelete(TaskModel task);
    }

    private final List<TaskModel> taskList;
    private final boolean isAdmin;
    private final OnTaskActionListener listener;

    public TaskAdapter(List<TaskModel> taskList, boolean isAdmin, OnTaskActionListener listener) {
        this.taskList = taskList;
        this.isAdmin = isAdmin;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        TaskModel task = taskList.get(position);

        holder.txtTaskTitle.setText(task.getTitle() != null ? task.getTitle() : "No Title");
        holder.txtTaskDesc.setText(task.getDescription() != null ? task.getDescription() : "");
        holder.txtTaskStatus.setText(task.getStatus() != null ? task.getStatus() : "Pending");

        String assigneeStr = task.getAssignedToName() != null && !task.getAssignedToName().isEmpty()
                ? task.getAssignedToName() : (task.getAssignedToEmail() != null ? task.getAssignedToEmail() : "Unassigned");
        holder.txtTaskAssignee.setText("Assigned to: " + assigneeStr);
        holder.txtTaskDate.setText(task.getDueDate() != null ? task.getDueDate() : "");

        String status = task.getStatus() != null ? task.getStatus().toLowerCase() : "pending";
        String nextStatus;
        String buttonText;

        if (status.contains("in progress")) {
            buttonText = "Mark Completed";
            nextStatus = "Completed";
        } else if (status.contains("completed")) {
            buttonText = "Reopen";
            nextStatus = "Pending";
        } else {
            buttonText = "Start Task";
            nextStatus = "In Progress";
        }

        holder.btnStatusAction.setText(buttonText);
        holder.btnStatusAction.setOnClickListener(v -> {
            if (listener != null) {
                listener.onStatusUpdate(task, nextStatus);
            }
        });

        if (isAdmin) {
            holder.btnDeleteTask.setVisibility(View.VISIBLE);
            holder.btnDeleteTask.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onTaskDelete(task);
                }
            });
        } else {
            holder.btnDeleteTask.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return taskList != null ? taskList.size() : 0;
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView txtTaskTitle, txtTaskStatus, txtTaskDesc, txtTaskAssignee, txtTaskDate;
        Button btnStatusAction, btnDeleteTask;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTaskTitle = itemView.findViewById(R.id.txtTaskTitle);
            txtTaskStatus = itemView.findViewById(R.id.txtTaskStatus);
            txtTaskDesc = itemView.findViewById(R.id.txtTaskDesc);
            txtTaskAssignee = itemView.findViewById(R.id.txtTaskAssignee);
            txtTaskDate = itemView.findViewById(R.id.txtTaskDate);
            btnStatusAction = itemView.findViewById(R.id.btnStatusAction);
            btnDeleteTask = itemView.findViewById(R.id.btnDeleteTask);
        }
    }
}
