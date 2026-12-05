package com.comp2042;

import javafx.scene.image.Image;

import java.awt.*;
import java.util.Random;

/**
 * Base class for all coin types. Places itself at a random free grid cell.
 */
public class Coin {
    private Point pos;
    private Image image = new Image("resources/views/res/redcoin.png");

    /**
     * Creates a coin at a random position that does not overlap the snake or obstacles.
     */
    public Coin(int x, int y, Snake snek, Obstacle obstacle) {
        int tx;
        int ty;
        do {
            Random rnd = new Random();

            tx = rnd.nextInt(x);
            ty = rnd.nextInt(y);
            pos = new Point(tx, ty);
        } while (snek.getHead().equals(pos) || snek.getBody().contains(pos) || obstacle.getObstacles().contains(pos));
    }

    /**
     * Returns a copy of this coin's grid position.
     */
    public Point getPos() {
        return new Point(pos);
    }

    /**
     * Returns the score awarded when the snake collects this coin. Overridden by subclasses.
     */
    public int getPoints() {
        int points = 5;
        return points;
    }

    /**
     * Returns the image used to draw this coin. Overridden by subclasses.
     */
    public Image getImage() {
        return image;
    }
}