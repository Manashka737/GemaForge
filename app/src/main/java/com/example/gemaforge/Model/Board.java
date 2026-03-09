package com.example.gemaforge.Model;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Board {
    List<BoardItem> items;
//    private PriorityPolicy priorityPolicy;

    public Board() {
        this.items = new ArrayList<>();
    }

    public void addTask(Task task) {
        BoardItem boardItem = new BoardItem(task);
        items.add(boardItem);
    }

    public void removeTask(int taskId) {
        items.remove(taskId);
    }

    List<BoardItem> getItems() {
        return items;
    }
    public void moveTask(int taskId, BoardItem.TaskStatus taskStatus) {
        for (BoardItem boardItem : items) {
            if (boardItem.getTask().getID() == taskId) {
                boardItem.moveTo(taskStatus);
                return;
            }
        }
    }

//    public void setPriorityPolicy(PriorityPolicy priorityPolicy) {
//        this.priorityPolicy = priorityPolicy;
//    }

    public void assignTask(int taskId, String assignee) {
        for (BoardItem item : items) {
            if (item.getTask().getID() == taskId) {
                item.assignTo(assignee);
                return;
            }
        }
        System.out.println("Задача с ID "+ taskId + " не найдена ");
    }

    public double getProcess() {
        if (items.isEmpty()) {
            return 0.0;
        }
        int done = 0;
        for (BoardItem item : items) {
            if (item.isDone()) {
                done++;
            }
        }
        return (double) (done * 100) / (double) items.size();
    }

    public Map<BoardItem.TaskStatus, List<BoardItem>> boardItemsGroupByStatus() {
        return items.stream()
                .collect(Collectors.groupingBy(BoardItem::getTaskStatus));
    }


    public void printBoard() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        Map<BoardItem.TaskStatus, List<BoardItem>> groupByStatus = boardItemsGroupByStatus();
        double size_tasks = items.size();

        groupByStatus.forEach((status, items) -> {

            double percentageOfTasks = (items.isEmpty()) ? 0 : (items.size() * 100) / size_tasks;
            System.out.println("\n" + "[" + status + "] : " + percentageOfTasks + "%");

//            if (priorityPolicy != null) {
//                items.sort((item1, item2) ->
//                        priorityPolicy.compare(item1.getTask(), item2.getTask()));
//            }

            items.forEach(item -> {
                Task task = item.getTask();
                String formateDate = (task.getStartTime() != null) ? task.getStartTime().format(formatter) : "нет даты";
                System.out.println(" - " + item.getTask().getTitle() + "\nДедлайн: (" + formateDate + ") исполнитель " + item.getAssignee());
            });
        });


    }
}
