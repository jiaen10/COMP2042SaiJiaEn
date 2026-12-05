package com.comp2042;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Random;
/**
 * The main controller for the Snake game.
 * Handles user input, game loop updates, collision detection, and UI updates.
 */
public class GameController {
    private Snake snek;
    private Coin coin;
    private GameView gameView;
    private Game game;
    private Stage stage;
    private Obstacle obstacle;

    // Refactored: Changed from public static to private instance variables
    private KeyCode key = KeyCode.LEFT;
    private KeyCode lastKey = KeyCode.LEFT;
    private boolean keyPressed = false;

    /**
     * Wires the controller to the snake, coin, game state, view, obstacle and stage,
     * and configures the animation rate for the chosen difficulty.
     */
    public GameController(Snake snek, Coin coin, Game game, GameView gameView, Obstacle obstacle, Stage stage) {
        this.snek = snek;
        this.coin = coin;
        this.gameView = gameView;
        this.game = game;
        this.stage = stage;

        this.obstacle = obstacle;
        animation.setCycleCount(Animation.INDEFINITE);
        animation.setRate(game.getSpeed());
    }

    private final Timeline animation = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
        if (snek.getDead()) {
            return;
        } else {

            if (key.equals(KeyCode.LEFT)) {
                snek.move('L');
            } else if (key.equals(KeyCode.RIGHT)) {
                snek.move('R');
            } else if (key.equals(KeyCode.UP)) {
                snek.move('U');
            } else if (key.equals(KeyCode.DOWN)) {
                snek.move('D');
            }

            if (snek.getDead()) {
                ScoreManager.saveHighScore(game.getScorePoints());
            }

            if (!snek.getDead() && snek.ateCoin(coin)) {
                powerCoin();
                game.incScore();
                if (game.gameWon()) {
                    ScoreManager.saveHighScore(game.getScorePoints());
                    gameView.drawGrid(coin, snek, obstacle, gameView.gc, false, 0);
                    return;
                }
                coin = CoinFactory.createCoin(game, snek, obstacle);
            }

            keyPressed = false;

            if (!snek.getDead() || snek.hitSelf()) {
                gameView.drawGrid(coin, snek, obstacle, gameView.gc, false, 0);
            }

            gameView.gameWon();
            gameView.gameOver(snek);
            gameView.updateScoreLabel();
            gameView.updateHighScoreLabel();
        }
    }));

    /**
     * Handles all keyboard input: arrow keys for turning, P to pause, Tab to restart,
     * +/- to rescale, and Esc to return to the main menu.
     */
    public void handle(KeyEvent event) {
        if (event.getCode().isArrowKey()) {
            if (animation.getStatus() == Animation.Status.PAUSED) {
                return; // ignore arrow keys while paused; only P resumes
            }
            animation.play();
        }

        if (valKey(event.getCode()) && !keyPressed) {
            lastKey = key;
            key = event.getCode();
            keyPressed = true;
            gameView.turnDir(snek, lastKey, key);
        }

        if (event.getCode().equals(KeyCode.P)) {
            if (animation.getStatus() == Animation.Status.RUNNING) {
                animation.pause();
                gameView.setPauseVisibility(true);
            } else if (animation.getStatus() == Animation.Status.PAUSED) {
                animation.play();
                gameView.setPauseVisibility(false);
            }
        }

        if (event.getCode().equals(KeyCode.TAB)) {
            reset();
        }

        if (event.getCode().equals(KeyCode.PLUS)) {
            gameView.scaleToFullscreen(true, stage, obstacle, snek, coin);
            gameView.setLargeFonts();
        }

        if (event.getCode().equals(KeyCode.MINUS)) {
            gameView.scaleToFullscreen(false, stage, obstacle, snek, coin);
            gameView.setSmallFonts();
        }

        if (event.getCode().equals(KeyCode.ESCAPE)) {
            ScoreManager.saveHighScore(game.getScorePoints());
            MainMenuController mainMenuController = new MainMenuController();
            mainMenuController.getViewManager().getPrimaryStage().show();
            mainMenuController.getViewManager().getGameStage().close();
        }
    }

    /**
     * Returns true if the new key is a valid turn, rejecting 180-degree reverses.
     */
    private boolean valKey(KeyCode newKey) {
        if (!newKey.isArrowKey()) {
            return false;
        }

        // Prevent 180-degree reverse movement
        switch (newKey) {
            case LEFT:
                return this.key != KeyCode.RIGHT;
            case RIGHT:
                return this.key != KeyCode.LEFT;
            case UP:
                return this.key != KeyCode.DOWN;
            case DOWN:
                return this.key != KeyCode.UP; // Fixed bug: was comparing to DOWN instead of UP
            default:
                return false;
        }
    }

    /**
     * Restarts the game: saves the high score, rebuilds the snake and coin,
     * and resets the score, obstacles and animation.
     */
    private void reset() {
        ScoreManager.saveHighScore(game.getScorePoints());

        animation.jumpTo(Duration.ZERO);
        animation.stop();
        gameView.setPauseVisibility(false);

        snek = new Snake(game.getWidth(), game.getHeight(), game.isNoBorder(), obstacle);
        coin = CoinFactory.createCoin(game, snek, obstacle);

        animation.setRate(game.getSpeed());
        key = KeyCode.LEFT;
        keyPressed = false;
        game.resetScore();
        obstacle.reset();

        gameView.gameWon();
        gameView.gameOver(snek);
        gameView.updateScoreLabel();
        gameView.updateHighScoreLabel();

        gameView.drawGrid(coin, snek, obstacle, gameView.gc, false, 0);
    }

    /**
     * Applies the effect of the coin just eaten (speed, wrap-around or new obstacles)
     * and adds its points to the score.
     */
    private void powerCoin() {
        animation.setRate(game.getSpeed());
        snek.ignoreBorders(false);
        if (coin.getClass().equals(RainbowCoin.class)) {
            RainbowCoin tempCoin = (RainbowCoin) coin;
            animation.setRate(game.getSpeed() + tempCoin.getSpeedBonus());
        } else if (coin.getClass().equals(SilverCoin.class)){
            Random rnd = new Random();
            obstacle.newObstacles(snek, coin, rnd.nextInt(game.getWidth() * game.getHeight()/ 20) +3);
            game.decMaxScore(obstacle.getObstacles().size());
        } else if (coin.getClass().equals(BlueCoin.class)) {
            snek.ignoreBorders(true);
        }
        game.addPoints(coin.getPoints());
    }
}