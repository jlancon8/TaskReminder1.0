package view;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Model;

public class View extends Stage {
    // This class serves as a base class for the application's view.
    // It extends Stage, which is a top-level JavaFX container.
    // Additional UI components and methods can be added here as needed.


    protected Model model;

    public VBox vbox;

    public MenuBarView menuBar;

    public TaskListView taskListView;

    // Constructor for the View class.
    public View(Model model) {
        this.model = model;
        this.setResizable(false);
        initWidgets();
        addWidgetsToScene();
        Scene scene = new Scene(vbox, 600, 300);
        this.setScene(scene);
    }

    public void display() {
        // Method to display the view.
        this.setTitle("Task reminder");
        this.show();
    }

    public void initWidgets() {
        // Initialize UI components here.
        vbox = new VBox();
        menuBar = new MenuBarView(model.getTranslator());
        taskListView = new TaskListView(model.getTranslator());
        taskListView.setTasks(model.getTasks());
    }

    public void addWidgetsToScene() {
        // Add widgets to the scene.
        vbox.getChildren().add(menuBar);
        vbox.getChildren().add(taskListView);
    }

    public Menu getMenu() {
        return menuBar.getMainMenu();
    }

    public MenuItem getNewTaskItem() {
        return menuBar.getNewTaskItem();
    }

    public TaskListView getTaskListView() {
        return taskListView;
    }



    public MenuItem getSettingsItem() {
        return menuBar.getSettingsItem();
    }

    public MenuItem getCloseItem() {
        return menuBar.getCloseItem();
    }



}
