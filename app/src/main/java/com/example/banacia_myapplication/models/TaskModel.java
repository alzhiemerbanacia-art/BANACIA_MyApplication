package com.example.banacia_myapplication.models;

public class TaskModel {
    private String taskId;
    private String title;
    private String description;
    private String assignedToUid;
    private String assignedToName;
    private String assignedToEmail;
    private String priority;
    private String status;
    private String dueDate;
    private String createdByUid;
    private String createdByName;
    private long timestamp;

    public TaskModel() {
    }

    public TaskModel(String taskId, String title, String description, String assignedToUid,
                     String assignedToName, String assignedToEmail, String priority,
                     String status, String dueDate, String createdByUid) {
        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.assignedToUid = assignedToUid;
        this.assignedToName = assignedToName;
        this.assignedToEmail = assignedToEmail;
        this.priority = priority;
        this.status = status;
        this.dueDate = dueDate;
        this.createdByUid = createdByUid;
    }

    public TaskModel(String taskId, String title, String description, String assignedToUid,
                     String assignedToName, String createdByUid, String createdByName,
                     String status, long timestamp) {
        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.assignedToUid = assignedToUid;
        this.assignedToName = assignedToName;
        this.createdByUid = createdByUid;
        this.createdByName = createdByName;
        this.status = status;
        this.timestamp = timestamp;
        this.dueDate = String.valueOf(timestamp);
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAssignedToUid() {
        return assignedToUid;
    }

    public void setAssignedToUid(String assignedToUid) {
        this.assignedToUid = assignedToUid;
    }

    public String getAssignedToName() {
        return assignedToName;
    }

    public void setAssignedToName(String assignedToName) {
        this.assignedToName = assignedToName;
    }

    public String getAssignedToEmail() {
        return assignedToEmail;
    }

    public void setAssignedToEmail(String assignedToEmail) {
        this.assignedToEmail = assignedToEmail;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getCreatedByUid() {
        return createdByUid;
    }

    public void setCreatedByUid(String createdByUid) {
        this.createdByUid = createdByUid;
    }

    public String getCreatedByName() {
        return createdByName;
    }

    public void setCreatedByName(String createdByName) {
        this.createdByName = createdByName;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
