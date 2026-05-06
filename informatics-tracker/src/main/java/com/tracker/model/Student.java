package com.tracker.model;

public class Student {

    private final int id;
    private String name;
    private final boolean[] tasks; // tasks[0..2] — сдал/не сдал

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.tasks = new boolean[3];
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public boolean[] getTasks() { return tasks.clone(); }

    public boolean isTaskDone(int taskIndex) {
        if (taskIndex < 0 || taskIndex >= tasks.length) {
            throw new IllegalArgumentException("Номер задачи должен быть от 1 до 3");
        }
        return tasks[taskIndex];
    }

    public void setTaskDone(int taskIndex, boolean done) {
        if (taskIndex < 0 || taskIndex >= tasks.length) {
            throw new IllegalArgumentException("Номер задачи должен быть от 1 до 3");
        }
        tasks[taskIndex] = done;
    }

    @Override
    public String toString() {
        return String.format("Student{id=%d, name='%s', tasks=[%s, %s, %s]}",
                id, name,
                tasks[0] ? "✓" : "✗",
                tasks[1] ? "✓" : "✗",
                tasks[2] ? "✓" : "✗");
    }
}
