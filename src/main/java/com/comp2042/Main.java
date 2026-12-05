package com.comp2042;

import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Entry point of the game. Starts the JavaFX application and opens the main menu.
 */
public class Main extends Application {

    private static ViewManager viewManager;

    /**
     * Called by JavaFX on startup. Creates the view manager and shows the main menu.
     */
    @Override
    public void start(Stage primaryStage) {
        viewManager = new ViewManager();
        viewManager.initalizeMainMenu();
    }

    /**
     * Launches the JavaFX application.
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Returns the shared view manager used to switch between screens.
     */
    public static ViewManager getViewManager() {
        return viewManager;
    }
}