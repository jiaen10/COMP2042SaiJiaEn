package com.comp2042;

import javafx.scene.image.Image;

/**
 * Silver coin. Worth 5 points and adds new obstacles to the board when collected.
 */
public class SilverCoin extends Coin {
    private Image image = new Image("resources/views/res/silvercoin.png");

    /**
     * Creates a silver coin at a random free position on the board.
     */
    public SilverCoin(int x, int y, Snake snek, Obstacle obstacle) {
        super(x, y, snek, obstacle);
    }

    /**
     * Returns the silver coin sprite.
     */
    public Image getImage() {
        return image;
    }

    /**
     * Returns the score awarded when the snake collects this coin, 5.
     */
    public int getPoints() {
        int points = 5;
        return points;
    }
}