package com.learn.list;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    public static void main(String[] args) {
        makeToDoList();
    }

    public static List<Task> makeToDoList() {
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task("Complete assignment"));
        tasks.add(new Task("Go for a run"));
        tasks.add(new Task("Buy groceries"));

        for (var task : tasks) {
            if (task.getDescription() == "Go for a run") {
                task.setCompleted(true);
            }
            System.out.println(task.getDescription() + " " + task.isCompleted());
        }
        return tasks;
    }
}
