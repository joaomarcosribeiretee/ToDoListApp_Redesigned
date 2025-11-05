package com.todolist.app;

public class Task {
    private int id;
    private String title;
    private String description;
    private String date;
    private int isCompleted; // 0 = não concluída, 1 = concluída

    public Task() {
    }

    public Task(String title, String description, String date) {
        this.title = title;
        this.description = description;
        this.date = date;
        this.isCompleted = 0;
    }

    public Task(int id, String title, String description, String date, int isCompleted) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.date = date;
        this.isCompleted = isCompleted;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getIsCompleted() {
        return isCompleted;
    }

    public void setIsCompleted(int isCompleted) {
        this.isCompleted = isCompleted;
    }

    public boolean isCompleted() {
        return isCompleted == 1;
    }

    public void setCompleted(boolean completed) {
        this.isCompleted = completed ? 1 : 0;
    }
}

