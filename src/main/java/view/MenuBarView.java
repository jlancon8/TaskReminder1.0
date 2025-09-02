package view;

import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import util.Translator;

public class MenuBarView extends MenuBar {

    private final Menu menu;
    private final MenuItem newTaskItem;
    private final MenuItem settingsItem;
    private final MenuItem closeItem;
    private final Menu helpMenu;

    private final Translator translator;

    public MenuBarView(Translator translator) {
        this.translator = translator;

        menu = new Menu();
        newTaskItem = new MenuItem();
        settingsItem = new MenuItem();
        closeItem = new MenuItem();
        helpMenu = new Menu();

        menu.getItems().addAll(newTaskItem, settingsItem, closeItem);
        this.getMenus().addAll(menu, helpMenu);

        refresh();
    }

    public void refresh() {
        menu.setText(translator.t("menu"));
        newTaskItem.setText(translator.t("new_task"));
        settingsItem.setText(translator.t("settings_item"));
        closeItem.setText(translator.t("close_item"));
        helpMenu.setText(translator.t("help"));
    }

    public Menu getMainMenu() {
        return menu;
    }

    public MenuItem getNewTaskItem() {
        return newTaskItem;
    }

    public MenuItem getSettingsItem() {
        return settingsItem;
    }

    public MenuItem getCloseItem() {
        return closeItem;
    }
}
