package com.example.banacia_myapplication.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.banacia_myapplication.models.TaskModel;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    private static final String PREF_NAME = "LocalTasksPref";
    private static final String KEY_TASKS = "tasks_json";

    public static List<TaskModel> getLocalTasks(Context context) {
        List<TaskModel> list = new ArrayList<>();
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String jsonStr = prefs.getString(KEY_TASKS, "[]");
        try {
            JSONArray array = new JSONArray(jsonStr);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                TaskModel task = new TaskModel(
                        obj.optString("taskId"),
                        obj.optString("title"),
                        obj.optString("description"),
                        obj.optString("assignedToUid"),
                        obj.optString("assignedToName"),
                        obj.optString("assignedToEmail"),
                        obj.optString("priority"),
                        obj.optString("status"),
                        obj.optString("dueDate"),
                        obj.optString("createdByUid")
                );
                list.add(task);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void saveLocalTasks(Context context, List<TaskModel> tasks) {
        JSONArray array = new JSONArray();
        if (tasks != null) {
            for (TaskModel t : tasks) {
                JSONObject obj = new JSONObject();
                try {
                    obj.put("taskId", t.getTaskId());
                    obj.put("title", t.getTitle());
                    obj.put("description", t.getDescription());
                    obj.put("assignedToUid", t.getAssignedToUid());
                    obj.put("assignedToName", t.getAssignedToName());
                    obj.put("assignedToEmail", t.getAssignedToEmail());
                    obj.put("priority", t.getPriority());
                    obj.put("status", t.getStatus());
                    obj.put("dueDate", t.getDueDate());
                    obj.put("createdByUid", t.getCreatedByUid());
                    array.put(obj);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY_TASKS, array.toString()).apply();
    }

    public static void addTask(Context context, TaskModel task) {
        List<TaskModel> current = getLocalTasks(context);
        current.add(task);
        saveLocalTasks(context, current);

        try {
            DatabaseReference dbRef = FirebaseDatabase.getInstance().getReference("tasks");
            dbRef.child(task.getTaskId()).setValue(task);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateStatus(Context context, String taskId, String newStatus) {
        List<TaskModel> current = getLocalTasks(context);
        for (TaskModel t : current) {
            if (taskId.equals(t.getTaskId())) {
                t.setStatus(newStatus);
                break;
            }
        }
        saveLocalTasks(context, current);

        try {
            DatabaseReference dbRef = FirebaseDatabase.getInstance().getReference("tasks");
            dbRef.child(taskId).child("status").setValue(newStatus);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteTask(Context context, String taskId) {
        List<TaskModel> current = getLocalTasks(context);
        List<TaskModel> updated = new ArrayList<>();
        for (TaskModel t : current) {
            if (!taskId.equals(t.getTaskId())) {
                updated.add(t);
            }
        }
        saveLocalTasks(context, updated);

        try {
            DatabaseReference dbRef = FirebaseDatabase.getInstance().getReference("tasks");
            dbRef.child(taskId).removeValue();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
