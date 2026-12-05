package com.comp2042;

import javafx.scene.image.Image;

/**
 * Rainbow coin. Worth 5 points and briefly speeds up the snake when collected.
 */
public class RainbowCoin extends Coin {
    private Image image = new Image("resources/views/res/rainbowcoin.png");

    /**
     * Creates a rainbow coin at a random free position on the board.
     */
    public RainbowCoin(int x, int y, Snake snek, Obstacle obstacle) {
        super(x, y, snek, obstacle);
    }

    /**
     * Returns the score awarded when the snake collects this coin, 5.
     */
    public int getPoints() {
        int points = 5;
        return points;
    }

    /**
     * Returns the extra animation rate added when the snake collects this coin.
     */
    public double getSpeedBonus() {
        double speedBonus = 5;
        return speedBonus;
    }

    /**
     * Returns the rainbow coin sprite.
     */
    public Image getImage() {
        return image;
    }
}