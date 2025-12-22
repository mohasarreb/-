package com.taskmanager;

public abstract class TaskComponent {
    public abstract String getName();

    @Override
    public String toString() {
        return getName();
    }

}
