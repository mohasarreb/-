package com.taskmanager;

import java.util.ArrayList;
import java.util.List;

public class TaskGroup extends TaskComponent {
    private String name;
    private List<TaskComponent> children = new ArrayList<>();

    public TaskGroup(String name) {
        this.name = name;
    }

    public void add(TaskComponent c) {
        children.add(c);
    }

    public void remove(TaskComponent c) {
        children.remove(c);
    }

    public List<TaskComponent> getChildren() {
        return children;
    }

    @Override
    public String getName() {
        return name;
    }
}
