package com.comp2042;

import javafx.scene.paint.Color;

/**
 * Holds the state of a single game session: grid size, score, speed and difficulty settings.
 */
public class Game {
    private Color color = Color.web("feffe4");
    private int width;
    private int height;
    private int score;
    private int maxScore;
    private double multiplier;
    private int scorePoints;
    private double speed;
    private boolean powerUp;
    private boolean noBorder;

    /**
     * Creates a game with the given grid size, power-up setting and difficulty.
     * Difficulty 'E' sets wrap-around borders, 'N' is normal, 'H' is fast.
     */
    public Game(int x, int y, boolean powerUp, char difficulty) {
        if (difficulty == 'E') {
            speed = 8.5;
            noBorder = true;
        } else if (difficulty == 'N') {
            speed = 8.5;
            noBorder = false;
        } else if (difficulty == 'H') {
            speed = 13;
            noBorder = false;
        }
        this.powerUp = powerUp;
        width = x;
        height = y;
        maxScore = x * y - 2;
        this.powerUp = powerUp;
        if (height > 50) {
            multiplier = 10;
        } else {
            multiplier = 20;
        }
    }

    /**
     * Returns true when the snake has filled the board.
     */
    public boolean gameWon() {
        return score == maxScore;
    }

    /**
     * Increases the snake length score by one.
     */
    public void incScore() {
        score++;
    }

    /**
     * Reduces the score needed to win when obstacles are removed.
     */
    public void decMaxScore(int num) {
        this.maxScore -= (num - 1);
    }

    /**
     * Returns the board width in cells.
     */
    public int getWidth() {
        return width;
    }

    /**
     * Returns the board height in cells.
     */
    public int getHeight() {
        return height;
    }

    /**
     * Resets both the length score and the points score to zero.
     */
    public void resetScore() {
        score = 0;
        scorePoints = 0;
    }

    /**
     * Returns the background colour of the board.
     */
    public Color getColor() {
        return color;
    }

    /**
     * Returns the cell size multiplier used when drawing the board.
     */
    public double getMultiplier() {
        return multiplier;
    }

    /**
     * Adds points earned from collecting a coin.
     */
    public void addPoints(int n) {
        scorePoints += n;
    }

    /**
     * Returns the player's points total.
     */
    public int getScorePoints() {
        return scorePoints;
    }

    /**
     * Returns true when power-ups are enabled.
     */
    public boolean isPowerUp() {
        return powerUp;
    }

    /**
     * Returns the current snake speed.
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Returns true when the snake wraps around the board edges instead of dying.
     */
    public boolean isNoBorder() {
        return noBorder;
    }
}