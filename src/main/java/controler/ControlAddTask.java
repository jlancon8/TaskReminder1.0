package controler;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import model.Model;
import model.Task;
import view.AddTaskView;
import view.View;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ControlAddTask implements EventHandler<ActionEvent> {

    private final View view;
    private final Model model;

    private final Controler controler;

    public ControlAddTask(Model model, View view, Controler controler) {
        this.view = view;
        this.model = model;
        this.controler = controler;
    }

    @Override
    public void handle(ActionEvent event) {
        AddTaskView addTaskView = new AddTaskView(model.getTranslator());
        addTaskView.show();

        addTaskView.getSaveButton().setOnAction(e -> {
            String title = addTaskView.getTaskTitle().trim();
            String priority = addTaskView.getSelectedPriorityKey();
            LocalDate date = addTaskView.getDueDate();
            int hour = addTaskView.getSelectedHour();
            int minute = addTaskView.getSelectedMinute();

            if (title.isEmpty() || priority == null || date == null) {
                System.out.println("All fields are required.");
                return;
            }

            LocalDateTime dateTime = date.atTime(hour, minute);
            Task task = new Task(title, dateTime, priority);
            model.addTask(task);
            view.taskListView.setTasks(model.getTasks());
            controler.getControlTaskList().refreshListeners();
            model.printTasks();

            System.out.println("Task added to model:");
            System.out.println(" - Title   : " + title);
            System.out.println(" - Priority: " + priority);
            System.out.println(" - Due At  : " + dateTime);

            addTaskView.close();
        });
    }
}
