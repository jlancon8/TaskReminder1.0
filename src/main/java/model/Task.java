package model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Task {

    private String id; // auto generated id
    private String name;
    private LocalDateTime limitTime;
    private String priority;

    public Task() {}

    public Task(String name, LocalDateTime limitTime, String priority) {
        this.id = UUID.randomUUID().toString(); // auto generated id
        this.name = name;
        this.limitTime = limitTime;
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getLimitTime() {
        return limitTime;
    }

    public void setLimitTime(LocalDateTime limitTime) {
        this.limitTime = limitTime;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
