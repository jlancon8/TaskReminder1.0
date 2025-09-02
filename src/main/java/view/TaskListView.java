package view;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import model.Task;
import util.Translator;

import java.time.format.DateTimeFormatter;
import java.util.*;

public class TaskListView extends VBox {

    private final VBox taskContainer;
    private final Map<Button, Task> editButtons = new HashMap<>();
    private final Map<Button, Task> deleteButtons = new HashMap<>();
    private final Translator translator;

    Label title;

    // Priorité pour le tri
    private static final Map<String, Integer> PRIORITY_ORDER = Map.of(
            "high", 1,
            "medium", 2,
            "low", 3
    );

    public TaskListView(Translator translator) {
        this.translator = translator;

        this.setPadding(new Insets(15));
        this.setSpacing(10);

        title = new Label(translator.t("task_list"));
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        taskContainer = new VBox(8);
        taskContainer.setPadding(new Insets(10));
        taskContainer.setStyle("-fx-background-color: #fafafa; -fx-border-color: #ddd; -fx-border-radius: 4px; -fx-background-radius: 4px;");

        ScrollPane scrollPane = new ScrollPane(taskContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setPrefHeight(300);

        this.getChildren().addAll(title, scrollPane);
    }

    public void setTasks(List<Task> tasks) {
        taskContainer.getChildren().clear();
        editButtons.clear();
        deleteButtons.clear();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        // Trier par priorité
        tasks.sort(Comparator.comparingInt(t -> PRIORITY_ORDER.getOrDefault(t.getPriority(), 99)));

        for (Task task : tasks) {
            HBox taskBox = new HBox(15);
            taskBox.setPadding(new Insets(8));
            taskBox.setStyle("-fx-background-color: white; -fx-border-color: #ccc; -fx-border-radius: 3px; -fx-background-radius: 3px;");
            taskBox.setMaxWidth(Double.MAX_VALUE);

            Label nameLabel = new Label(task.getName());
            nameLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
            nameLabel.setPrefWidth(200);

            Label dueLabel = new Label(task.getLimitTime().format(formatter));
            dueLabel.setPrefWidth(160);

            Label priorityLabel = new Label(translator.t(task.getPriority()));
            priorityLabel.setPrefWidth(100);
            priorityLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-alignment: center; -fx-padding: 4px;");
            // Couleur de fond selon priorité
            switch (task.getPriority()) {
                case "high" -> priorityLabel.setStyle(priorityLabel.getStyle() + "-fx-background-color: #e74c3c;"); // rouge
                case "medium" -> priorityLabel.setStyle(priorityLabel.getStyle() + "-fx-background-color: #f39c12;"); // orange
                case "low" -> priorityLabel.setStyle(priorityLabel.getStyle() + "-fx-background-color: #27ae60;"); // vert
            }

            Image editIcon = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/static/icons/edit.png")));
            Image deleteIcon = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/static/icons/delete.png")));

            ImageView editImageView = new ImageView(editIcon);
            editImageView.setFitWidth(24);
            editImageView.setFitHeight(24);

            ImageView deleteImageView = new ImageView(deleteIcon);
            deleteImageView.setFitWidth(24);
            deleteImageView.setFitHeight(24);

            Button editButton = new Button();
            editButton.setGraphic(editImageView);
            editButton.setStyle("-fx-background-color: transparent;");

            Button deleteButton = new Button();
            deleteButton.setGraphic(deleteImageView);
            deleteButton.setStyle("-fx-background-color: transparent;");

            // Stockage dans les maps
            editButtons.put(editButton, task);
            deleteButtons.put(deleteButton, task);

            HBox.setHgrow(nameLabel, Priority.ALWAYS);

            taskBox.getChildren().addAll(nameLabel, dueLabel, priorityLabel, editButton, deleteButton);
            taskContainer.getChildren().add(taskBox);
        }
    }

    public void refresh() {
        title.setText(translator.t("task_list"));
    }

    public Map<Button, Task> getEditButtons() {
        return editButtons;
    }

    public Map<Button, Task> getDeleteButtons() {
        return deleteButtons;
    }
}
