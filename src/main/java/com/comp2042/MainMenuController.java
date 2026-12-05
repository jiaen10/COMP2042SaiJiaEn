package com.comp2042;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * Controls the main menu screen and launches a new game when the player starts.
 */
public class MainMenuController {

    private static final int X_VALUE = 20;
    private static final int Y_VALUE = 20;
    private static final boolean POWER_UP = true;
    private static final char DIFFICULTY = 'N';

    private Scene gameScene;

    private ViewManager viewManager = Main.getViewManager();

    /**
     * Starts a new game: builds the game scene, shows the game stage and hides the menu.
     */
    public void handleStart() {
        viewManager.initGameStage();

        Stage gameStage = viewManager.getGameStage();
        launchSnake(gameStage);
        gameStage.setScene(gameScene);
        viewManager.getPrimaryStage().close();
        gameStage.show();
    }

    /**
     * Creates the game objects, controller and UI layout for a new game.
     */
    private void launchSnake(Stage gameStage) {
        Game game = new Game(X_VALUE, Y_VALUE, POWER_UP, DIFFICULTY);
        Obstacle obstacle = new Obstacle(game.getWidth(), game.getHeight());
        Snake snek = new Snake(game.getWidth(), game.getHeight(), game.isNoBorder(), obstacle);
        Coin coin = new Coin(game.getWidth(), game.getHeight(), snek, obstacle);

        GameView gameView = new GameView(game);
        GameController controller = new GameController(snek, coin, game, gameView, obstacle, gameStage);

        StackPane gamePane = new StackPane();
        gameScene = new Scene(gamePane, game.getWidth() * game.getMultiplier(), game.getHeight() * game.getMultiplier());

        gameScene.setOnKeyPressed(controller::handle);

        gameView.makeScene(gameScene, snek, coin);

        gamePane.getChildren().addAll(
                gameView.gridCanvas,
                gameView.gameOverLabel,
                gameView.gameWonLabel,
                gameView.scoreLabel,
                gameView.highScoreLabel,
                gameView.pauseLabel
        );

        gamePane.setPadding(new Insets(10));

        // Center labels
        gamePane.setAlignment(gameView.gameOverLabel, Pos.CENTER);
        gamePane.setAlignment(gameView.gameWonLabel, Pos.CENTER);
        gamePane.setAlignment(gameView.pauseLabel, Pos.CENTER);

        // Top Left for Score
        gamePane.setAlignment(gameView.scoreLabel, Pos.TOP_LEFT);

        // Top Center for High Score, pushed down and slightly right
        gamePane.setAlignment(gameView.highScoreLabel, Pos.TOP_CENTER);
        StackPane.setMargin(gameView.highScoreLabel, new Insets(30, 0, 0, 10));
    }

    /**
     * Returns the shared view manager.
     */
    public ViewManager getViewManager() {
        return viewManager;
    }

    /**
     * Returns the default board width used when starting a game.
     */
    public static int getxValue() {
        return X_VALUE;
    }

    /**
     * Returns the default board height used when starting a game.
     */
    public static int getyValue() {
        return Y_VALUE;
    }
}