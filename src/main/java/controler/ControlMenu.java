package controler;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import model.Model;
import model.Settings;
import util.Translator;
import view.AddTaskView;
import view.SettingsView;
import view.View;

public class ControlMenu implements EventHandler<ActionEvent> {

    private final View view;
    private final Model model;

    Controler controler;

    public ControlMenu(Model model, View view, Controler controler) {
        this.view = view;
        this.model = model;
        this.controler = controler;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        if (actionEvent.getSource() == view.getNewTaskItem()) {
            System.out.println("New task clicked");
            AddTaskView addTaskView = new AddTaskView(model.getTranslator());
            addTaskView.show();
        } else if (actionEvent.getSource() == view.getCloseItem()) {
            System.out.println("Close clicked");
        } else if (actionEvent.getSource() == view.getSettingsItem()) {
            System.out.println("Settings clicked");

            SettingsView settingsView = new SettingsView(model.getTranslator());
            settingsView.show(model.getSettings());

            settingsView.getSaveButton().setOnAction(e -> {
                Settings updatedSettings = settingsView.getSettingsFromUI();

                model.setSettings(updatedSettings);
                model.getTranslator().setLanguage(updatedSettings.getLanguage());
                view.menuBar.refresh();
                view.taskListView.refresh();

                System.out.println("Settings saved: " +
                        "Language=" + updatedSettings.getLanguage() +
                        ", Theme=" + updatedSettings.getTheme() +
                        ", Notifications=" + updatedSettings.isNotificationsEnabled());

                applyTheme(updatedSettings.getTheme());


                view.getTaskListView().setTasks(model.getTasks());
                controler.getControlTaskList().refreshListeners();
                settingsView.close();
            });

            settingsView.getCancelButton().setOnAction(e -> settingsView.close());
        }
    }

    private void applyTheme(String theme) {

    }
}
