package com.taskmanager;

public interface Command {
    void execute();
    void undo();
}
