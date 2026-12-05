package com.comp2042;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Creates and holds the main menu and game stages, and switches between them.
 */
public class ViewManager {

    private Stage primaryStage = new Stage();
    private AnchorPane root;

    private Stage gameStage;

    private Image snakeLogo = new Image("resources/views/res/SnakeLogoWhite.png");

    /**
     * Creates a view manager. Stages are set up by the other methods.
     */
    public ViewManager() {
    }

    /**
     * Loads the main menu FXML and shows it in the primary stage.
     */
    public void initalizeMainMenu() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(Main.class.getResource("/resources/views/MainMenu.fxml"));
            root = loader.load();
        } catch (IOException exception) {
            exception.printStackTrace();
        }

        Scene mainScene = new Scene(root);

        primaryStage.setScene(mainScene);
        primaryStage.setResizable(false);
        primaryStage.getIcons().add(snakeLogo);
        primaryStage.setTitle("Snake Game");
        primaryStage.show();
    }

    /**
     * Returns the main menu stage.
     */
    public Stage getPrimaryStage() {
        return primaryStage;
    }

    /**
     * Creates the game stage with the shared title and icon.
     */
    public void initGameStage() {
        gameStage = new Stage();
        gameStage.setTitle("Snake Game");
        gameStage.getIcons().add(snakeLogo);
        gameStage.setResizable(false);
    }

    /**
     * Returns the game stage.
     */
    public Stage getGameStage() {
        return gameStage;
    }
}