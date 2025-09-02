package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.Settings;
import util.Translator;

public class SettingsView {

    private Stage stage;

    private final ComboBox<String> languageComboBox = new ComboBox<>();
    private final ComboBox<String> themeComboBox = new ComboBox<>();
    private final CheckBox notificationsCheckBox = new CheckBox();

    private final Button saveButton = new Button();
    private final Button cancelButton = new Button();

    private final Translator translator;

    public SettingsView(Translator translator) {
        this.translator = translator;
    }

    public void show(Settings settings) {
        stage = new Stage();
        stage.setTitle(translator.t("settings"));
        stage.setResizable(false);
        stage.initModality(Modality.APPLICATION_MODAL);

        Label languageLabel = new Label(translator.t("language") + ":");
        languageComboBox.getItems().addAll("English", "Français");
        languageComboBox.setValue(settings.getLanguage());

        Label themeLabel = new Label(translator.t("theme") + ":");
        themeComboBox.getItems().addAll("Light", "Dark", "Ultra Dark");
        themeComboBox.setValue(settings.getTheme());

        notificationsCheckBox.setText(translator.t("notifications"));
        notificationsCheckBox.setSelected(settings.isNotificationsEnabled());

        saveButton.setText(translator.t("save"));
        cancelButton.setText(translator.t("cancel"));

        HBox buttonBox = new HBox(10, saveButton, cancelButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setPrefWidth(400);
        layout.getChildren().addAll(languageLabel, languageComboBox,
                themeLabel, themeComboBox,
                notificationsCheckBox,
                new Separator(),
                buttonBox);

        Scene scene = new Scene(layout);
        stage.setScene(scene);
        stage.show();
    }

    public void close() {
        if (stage != null) stage.close();
    }

    public Settings getSettingsFromUI() {
        Settings s = new Settings();
        s.setLanguage(languageComboBox.getValue());
        s.setTheme(themeComboBox.getValue());
        s.setNotificationsEnabled(notificationsCheckBox.isSelected());
        return s;
    }

    public Button getSaveButton() { return saveButton; }
    public Button getCancelButton() { return cancelButton; }
}
