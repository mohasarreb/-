package com.taskmanager;

import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    private static TaskRepository instance = new TaskRepository();
    public static TaskRepository getInstance() { return instance; }

    private List<TaskComponent> roots = new ArrayList<>();

    public List<TaskComponent> getRoots() {
        return roots;
    }

    public void addRoot(TaskComponent c) {
        roots.add(c);
    }

    public void deleteRoot(TaskComponent c) {
        roots.remove(c);
    }
}
