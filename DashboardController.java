package com.taskmanager;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class DashboardController {

    @FXML private TreeView<TaskComponent> treeView ;
    @FXML private TextField txtTaskName;
    @FXML private ComboBox<TaskComponent> parentBox;

    private TaskRepository repo = TaskRepository.getInstance();
    private CommandInvoker invoker = new CommandInvoker();

    @FXML
    public void initialize() {
        TreeItem<TaskComponent> root = new TreeItem<>();
        root.setExpanded(true);
        treeView.setRoot(root);
        treeView.setShowRoot(false);

        refreshTree();
    }


    private void refreshParents() {
        parentBox.getItems().clear();
        parentBox.getItems().add(null);

        for (TaskComponent c : repo.getRoots()) {
            if (c instanceof TaskGroup) {
                parentBox.getItems().add(c);
            }
        }
    }

    private void refreshTree() {
        TreeItem<TaskComponent> root = treeView.getRoot();
        root.getChildren().clear();

        for (TaskComponent c : repo.getRoots()) {
            root.getChildren().add(buildNode(c));
        }
    }

    private TreeItem<TaskComponent> buildNode(TaskComponent component) {
        TreeItem<TaskComponent> item = new TreeItem<>(component);
        item.setExpanded(true);

        if (component instanceof TaskGroup) {
            TaskGroup group = (TaskGroup) component;
            for (TaskComponent child : group.getChildren()) {
                item.getChildren().add(buildNode(child));
            }
        }

        return item;
    }

    @FXML
    private void addTask() {
        String name = txtTaskName.getText();
        if (name.isEmpty()) return;

        TaskGroup parent = null;

        TreeItem<TaskComponent> selected = treeView.getSelectionModel().getSelectedItem();
        if (selected != null && selected.getValue() instanceof TaskGroup) {
            parent = (TaskGroup) selected.getValue();
        }

        Task t = new Task(name);
        invoker.execute(new AddTaskCommand(repo, parent, t));

        txtTaskName.clear();
        refreshParents();
        refreshTree();
    }


    @FXML
    private void deleteTask() {
        int index = treeView.getSelectionModel().getSelectedIndex();
        if (index == -1) return;

        TaskComponent item = repo.getRoots().get(index);
        DeleteTaskCommand cmd = new DeleteTaskCommand(repo, null, item);
        invoker.execute(cmd);
        refreshTree();
    }
    @FXML
    private void addGroup() {
        String name = txtTaskName.getText();
        if (name.isEmpty()) return;

        TaskGroup group = new TaskGroup(name);
        AddTaskCommand cmd = new AddTaskCommand(repo, null, group);
        invoker.execute(cmd);

        refreshTree();
        txtTaskName.clear();
    }

    @FXML
    private void undoAction() {
        invoker.undo();
        refreshTree();
    }
}
