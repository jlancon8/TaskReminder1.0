package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.Task;
import util.Translator;

public class DeleteTaskView {

    private boolean confirmed = false;
    private final Translator translator;

    public DeleteTaskView(Translator translator) {
        this.translator = translator;
    }

    public boolean show(Task task) {
        Stage stage = new Stage();
        stage.setTitle(translator.t("delete_task"));
        stage.setResizable(false);
        stage.initModality(Modality.APPLICATION_MODAL);

        Label message = new Label(translator.t("delete_confirm") + ":\n\"" + task.getName() + "\" ?");

        Button yesButton = new Button(translator.t("yes"));
        Button noButton = new Button(translator.t("no"));

        yesButton.setOnAction(e -> {
            confirmed = true;
            stage.close();
        });

        noButton.setOnAction(e -> {
            confirmed = false;
            stage.close();
        });

        HBox buttons = new HBox(10, yesButton, noButton);
        buttons.setAlignment(Pos.CENTER);

        VBox layout = new VBox(15, message, buttons);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));

        Scene scene = new Scene(layout, 300, 150);
        stage.setScene(scene);
        stage.showAndWait();

        return confirmed;
    }
}
