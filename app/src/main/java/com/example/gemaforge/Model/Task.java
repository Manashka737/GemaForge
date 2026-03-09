package com.example.gemaforge.Model;


import java.time.LocalDate;

public class Task {
    private final int id;
    private String title;
    int estimateHours; //Оценка трудоемкости
    private LocalDate startTime;
    public Task(int id, String title, LocalDate time,int estimateHours) {
        if (estimateHours < 0) {
            throw new IllegalArgumentException("estimateHours cannot be negative");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("title cannot be null or empty");
        }
        this.id = id;
        this.title = title;
        this.startTime = time;
        this.estimateHours = estimateHours;
    }
    public String getTitle() {
        return title;
    }
    public int getID() {
        return id;
    }
    int getEstimateHours() {
        return estimateHours;
    }
    LocalDate getStartTime() {
        return startTime;
    }
    @Override
    public String toString() {
        return "Task{" +"id=" + getID() + ", title='" + getTitle() + '\'' + ", estimateHours='" + getEstimateHours() + '\'' +  '}';
    }
}

