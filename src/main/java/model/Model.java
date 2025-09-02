package model;

import model.storage.SettingsStorage;
import model.storage.TaskStorage;
import util.Translator;

import java.util.List;

public class Model {

    private final List<Task> tasks;

    private final TaskStorage taskStorage = new TaskStorage();

    private Translator translator;
    private Settings settings;
    private final SettingsStorage settingsStorage = new SettingsStorage();

    public Model() {
        // Load tasks
        tasks = taskStorage.loadTasks();
        if (tasks != null) {
            System.out.println("Tasks loaded successfully. Total tasks: " + tasks.size());
        } else {
            System.out.println("No tasks found, starting with an empty task list.");
        }

        // Load settings
        settings = settingsStorage.load();
        System.out.println("Settings loaded: Language=" + settings.getLanguage() +
                ", Theme=" + settings.getTheme() +
                ", Notifications=" + settings.isNotificationsEnabled());
        translator = new Translator(settings.getLanguage());
    }

    public void addTask(Task task) {
        tasks.add(task);
        taskStorage.saveTasks(tasks);
    }

    public Settings getSettings() {
        return settings;
    }

    public void applySettings(Settings settings) {
        setSettings(settings);
    }

    public void setSettings(Settings settings) {
        if (settings == null) return;
        this.settings = settings;
        settingsStorage.save(settings);
    }

    public void editTask(Task task) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(task.getId())) {
                tasks.set(i, task);
                taskStorage.saveTasks(tasks);
                return;
            }
        }
        throw new IllegalArgumentException("Task with ID " + task.getId() + " not found.");
    }


    public void deleteTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }
        deleteTask(task.getId());
    }

    public void deleteTask(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Task ID cannot be null or empty");
        }
        boolean removed = tasks.removeIf(t -> t.getId().equals(id));
        if (removed) {
            taskStorage.saveTasks(tasks);
        } else {
            throw new IllegalArgumentException("Task with ID " + id + " not found.");
        }
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void clearTasks() {
        tasks.clear();
        taskStorage.saveTasks(tasks);
    }

    public Task getTask(int index) {
        if (index < 0 || index >= tasks.size()) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + tasks.size());
        }
        return tasks.get(index);
    }

    public int getTaskCount() {
        return tasks.size();
    }

    public void removeTask(int index) {
        if (index < 0 || index >= tasks.size()) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + tasks.size());
        }
        tasks.remove(index);
        taskStorage.saveTasks(tasks);
    }

    public void removeTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }
        tasks.remove(task);
        taskStorage.saveTasks(tasks);
    }

    public void updateTask(int index, Task task) {
        if (index < 0 || index >= tasks.size()) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + tasks.size());
        }
        tasks.set(index, task);
        taskStorage.saveTasks(tasks);
    }

    public boolean isEmpty() {
        return tasks.isEmpty();
    }

    public void printTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);
            System.out.println("Task " + (i + 1) + ": " + task.getName() + ", Due: " + task.getLimitTime() + ", Priority: " + task.getPriority());
        }
    }

    public Translator getTranslator() {
        return translator;
    }
}
