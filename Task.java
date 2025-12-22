package com.taskmanager;

public class Task extends TaskComponent {
    private String name;

    public Task(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }
}
