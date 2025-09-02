import controler.Controler;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import model.Model;
import view.View;

public class Main extends Application {

    Model model;

    View view;

    Controler controler;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        model = new Model();
        view = new View(model);
        controler = new Controler(view, model);
        controler.addListeners();
        view.display();
    }
}