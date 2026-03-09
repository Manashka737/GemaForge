package com.example.gemaforge.Model;

public class BoardItem {
    public enum TaskStatus {
        Schedule,
        TODO,
        IN_PROGRESS,
        DONE
    }

    private final Task task;
    private TaskStatus taskStatus;
    private String assignee;

    BoardItem(Task task) {
        this.task = task;
        this.taskStatus=TaskStatus.TODO;
    }
    public boolean isDone()
    {
        return this.taskStatus.equals(TaskStatus.DONE);
    }
    public void moveTo(TaskStatus status)
    {
        this.taskStatus = status;
    }

    public void assignTo(String assignee)
    {
        if (assignee == null)
        {
            throw new NullPointerException("assignee is null");
        }
        this.assignee=assignee;
    }

    public TaskStatus getTaskStatus()
    {
        return taskStatus;
    }
    public String getAssignee()
    {
        return assignee;
    }
    public Task getTask()
    {
        return task;
    }
}
