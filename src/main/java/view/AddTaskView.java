package view;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import util.Translator;

import java.time.LocalDate;

public class AddTaskView {

    private final TextField titleField = new TextField();
    private final ComboBox<String> priorityComboBox = new ComboBox<>();
    private final DatePicker dueDatePicker = new DatePicker();
    private final Spinner<Integer> hourSpinner = new Spinner<>(0, 23, 12);
    private final Spinner<Integer> minuteSpinner = new Spinner<>(0, 59, 0);
    private final Button saveButton = new Button();

    private final Translator translator;
    private Stage stage;

    public AddTaskView(Translator translator) {
        this.translator = translator;
    }

    public void show() {
        stage = new Stage();
        stage.setTitle(translator.t("add_task"));
        stage.setResizable(false);
        stage.initModality(Modality.APPLICATION_MODAL);

        Label titleLabel = new Label(translator.t("task_title") + ":");
        titleField.setPromptText(translator.t("enter_task_title"));

        Label priorityLabel = new Label(translator.t("priority") + ":");
        priorityComboBox.setItems(FXCollections.observableArrayList("high", "medium", "low"));
        priorityComboBox.setPromptText(translator.t("select_priority"));

        // Traduction dans l'affichage
        priorityComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(String key) {
                if (key == null) return "";
                return translator.t(key);
            }
            @Override
            public String fromString(String string) {
                return string; // jamais utilisé
            }
        });

        Label dateLabel = new Label(translator.t("due_date") + ":");
        dueDatePicker.setPromptText(translator.t("select_date"));

        Label timeLabel = new Label(translator.t("due_time") + ":");
        hourSpinner.setEditable(true);
        minuteSpinner.setEditable(true);
        hourSpinner.setPrefWidth(70);
        minuteSpinner.setPrefWidth(70);

        HBox timeBox = new HBox(10,
                new Label(translator.t("hour") + ":"), hourSpinner,
                new Label(translator.t("minute") + ":"), minuteSpinner);
        timeBox.setAlignment(Pos.CENTER_LEFT);

        saveButton.setText(translator.t("save"));
        HBox buttonBox = new HBox(saveButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);

        VBox layout = new VBox(12);
        layout.setPadding(new Insets(15));
        layout.getChildren().addAll(
                titleLabel, titleField,
                priorityLabel, priorityComboBox,
                dateLabel, dueDatePicker,
                timeLabel, timeBox,
                buttonBox
        );

        Scene scene = new Scene(layout, 350, 330);
        stage.setScene(scene);
        stage.show();
    }

    public void close() {
        if (stage != null) stage.close();
    }

    public String getTaskTitle() {
        return titleField.getText();
    }

    public String getSelectedPriorityKey() {
        return priorityComboBox.getValue(); // "high"/"medium"/"low"
    }

    public LocalDate getDueDate() {
        return dueDatePicker.getValue();
    }

    public int getSelectedHour() {
        return hourSpinner.getValue();
    }

    public int getSelectedMinute() {
        return minuteSpinner.getValue();
    }

    public Button getSaveButton() {
        return saveButton;
    }

    public void setPriority(String key) {
        priorityComboBox.setValue(key);
    }

    public String getPriorityTranslated() {
        String key = priorityComboBox.getValue();
        return translator.t(key);
    }
}
