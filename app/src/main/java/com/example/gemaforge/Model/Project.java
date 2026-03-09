package com.example.gemaforge.Model;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Entity (tableName = "projects")
public class Project {
    @PrimaryKey (autoGenerate = true)
    private int id;
    private String name;
    @Ignore
    private Board board;
    private LocalDate projectDedline;
//    private NotificationChannel notificationChannel;
    public Project(int id, String name,LocalDate projectDedline){
        this.id = id;
        this.name = name;
        this.projectDedline = projectDedline;
        this.board = new Board();
    }
    public void addTask(Task task)
    {
        board.addTask(task);
    }
    public void removeTask(int taskId)
    {
        board.removeTask(taskId);
    }
    public int  getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }

    public LocalDate getProjectDedline() {
        return projectDedline;
    }


    public void setProjectDedline(LocalDate projectDedline) {
        this.projectDedline = projectDedline;
    }


    public String getFormattedDeadline() {
        if (projectDedline == null) return " ";
        java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return projectDedline.format(formatter);
    }

    public void moveTask (int taskId, BoardItem.TaskStatus status)
    {
        board.moveTask(taskId,status);
    }
    public double getProgectProgress()
    {
        return board.getProcess();
    }
    public void showBoard()
    {
        board.printBoard();
    }
    Board getBoard()
    {
        return board;
    }

//    public void setNotifyChannel (NotificationChannel notificationChannel)
//    {
//        this.notificationChannel = notificationChannel;
//    }
//    public NotificationChannel getNotifyChannel()
//    {
//        return notificationChannel;
//    }
}
