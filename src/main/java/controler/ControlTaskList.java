package controler;

import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import model.Model;
import model.Task;
import view.EditTaskView;
import view.TaskListView;
import view.DeleteTaskView;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicReference;

public class ControlTaskList implements EventHandler<MouseEvent> {

    private final Model model;
    private final TaskListView taskListView;
    private final Controler controler;

    public ControlTaskList(Model model, TaskListView taskListView, Controler controler) {
        this.model = model;
        this.taskListView = taskListView;
        this.controler = controler;

        // attach listeners to buttons
        refreshListeners();
    }

    @Override
    public void handle(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() instanceof Button btn) {
            AtomicReference<Task> task = new AtomicReference<>(taskListView.getEditButtons().get(btn));

            // === EDIT ===
            if (task.get() != null) {
                System.out.println("Edit clicked for task: " + task.get().getName() + " (id=" + task.get().getId() + ")");
                EditTaskView editTaskView = new EditTaskView(model.getTranslator());
                editTaskView.show(task.get());

                editTaskView.getSaveButton().setOnAction(e -> {
                    String title = editTaskView.getTaskTitle().trim();
                    String priority = editTaskView.getSelectedPriorityKey();
                    LocalDate date = editTaskView.getDueDate();
                    int hour = editTaskView.getSelectedHour();
                    int minute = editTaskView.getSelectedMinute();

                    if (title.isEmpty() || priority == null || date == null) {
                        System.out.println("All fields are required.");
                        return;
                    }

                    LocalDateTime dateTime = date.atTime(hour, minute);

                    // modify the task
                    Task t = task.get();
                    t.setName(title);
                    t.setPriority(priority);
                    t.setLimitTime(dateTime);

                    model.editTask(t); // update via the model
                    taskListView.setTasks(model.getTasks()); // refresh UI
                    controler.getControlTaskList().refreshListeners();

                    System.out.println("Task edited:");
                    System.out.println(" - Title   : " + title);
                    System.out.println(" - Priority: " + priority);
                    System.out.println(" - Due At  : " + dateTime);

                    editTaskView.close();
                });
                return;
            }

            // === DELETE ===
            task.set(taskListView.getDeleteButtons().get(btn));
            if (task.get() != null) {
                System.out.println("Delete clicked for task: " + task.get().getName() + " (id=" + task.get().getId() + ")");

                DeleteTaskView deleteTaskView = new DeleteTaskView(model.getTranslator());
                boolean confirmed = deleteTaskView.show(task.get());

                if (confirmed) {
                    model.deleteTask(task.get().getId()); // delete via the ID
                    taskListView.setTasks(model.getTasks()); // refresh UI
                    controler.getControlTaskList().refreshListeners();

                    System.out.println("Task deleted: " + task.get().getName());
                } else {
                    System.out.println("Deletion cancelled.");
                }
            }
        }
    }

    public void refreshListeners() {
        for (Button btn : taskListView.getEditButtons().keySet()) {
            btn.setOnMouseClicked(this);
        }
        for (Button btn : taskListView.getDeleteButtons().keySet()) {
            btn.setOnMouseClicked(this);
        }
    }
}
