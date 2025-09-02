package controler;


import model.Model;
import util.Translator;
import view.View;

public class Controler {

    View view;

    Model model;


    ControlMenu controlMenu;
    ControlAddTask controlAddTask;
    ControlTaskList controlTaskList;






    public Controler(View view, Model model) {
        this.view = view;
        this.model = model;

    }

    public void addListeners() {
        controlMenu = new ControlMenu(model, view, this);
        controlAddTask = new ControlAddTask(model, view, this);
        controlTaskList = new ControlTaskList(model, view.getTaskListView(), this);
        view.getMenu().setOnAction(controlMenu);
        view.getNewTaskItem().setOnAction(controlMenu);
        view.getCloseItem().setOnAction(controlMenu);
        view.getSettingsItem().setOnAction(controlMenu);
        view.getNewTaskItem().setOnAction(controlAddTask);
        view.getTaskListView().setOnMouseClicked(controlTaskList);
    }

    public ControlTaskList getControlTaskList() {
        return controlTaskList;
    }


}
