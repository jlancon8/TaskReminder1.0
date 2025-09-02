package model.storage;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import model.Task;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TaskStorage {

    private static final String FILE_PATH = "tasks.json";
    private final ObjectMapper mapper;

    public TaskStorage() {
        mapper = new ObjectMapper();
        // important: save the module for Java 8 date/time types
        mapper.registerModule(new JavaTimeModule());
    }

    public void saveTasks(List<Task> tasks) {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(FILE_PATH), tasks);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Task> loadTasks() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists() || file.length() == 0) {
                return new ArrayList<>();
            }
            Task[] tasks = mapper.readValue(file, Task[].class);
            return new ArrayList<>(Arrays.asList(tasks));
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
