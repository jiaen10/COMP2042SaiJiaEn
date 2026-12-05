package com.comp2042;

import javafx.scene.image.Image;

/**
 * Blue coin worth 5 points. Lowest-value coin type.
 */
public class BlueCoin extends Coin {

    /** Sprite displayed for this coin. */
    private Image image = new Image("resources/views/res/bluecoin.png");

    /**
     * Creates a blue coin at the given grid position.
     */
    public BlueCoin(int x, int y, Snake snek, Obstacle obstacle) {
        super(x, y, snek, obstacle);
    }

    /**
     * Returns the score awarded when the snake collects this coin.
     */
    public int getPoints() {
        int points = 5;
        return points;
    }

    /**
     * Returns the image used to draw this coin.
     */
    public Image getImage() {
        return image;
    }
}