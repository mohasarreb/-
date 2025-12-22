package com.taskmanager;

public class AddTaskCommand implements Command {

    private TaskRepository repo;
    private TaskGroup parentGroup;
    private TaskComponent item;

    public AddTaskCommand(TaskRepository repo, TaskGroup parent, TaskComponent item) {
        this.repo = repo;
        this.parentGroup = parent;
        this.item = item;
    }

    @Override
    public void execute() {
        if (parentGroup == null)
            repo.addRoot(item);
        else
            parentGroup.add(item);
    }

    @Override
    public void undo() {
        if (parentGroup == null)
            repo.deleteRoot(item);
        else
            parentGroup.remove(item);
    }
}
