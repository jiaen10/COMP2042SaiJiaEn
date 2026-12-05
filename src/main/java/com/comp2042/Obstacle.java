package com.comp2042;

import javafx.scene.paint.Color;

import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

/**
 * Holds the obstacle blocks placed on the board, usually created by silver coins.
 */
public class Obstacle {
    private Color color = Color.BLACK;
    private ArrayList<Point> obstacles = new ArrayList<>();
    private int x;
    private int y;

    /**
     * Creates an obstacle manager for a board of the given size.
     */
    public Obstacle(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Adds up to {@code amount} new obstacles at random free positions.
     * Stops early once there are more than 50 obstacles.
     */
    public void newObstacles(Snake snek, Coin coin, int amount) {
        if (obstacles.size() > 50) {
            return;
        }
        Random rnd = new Random();
        Point p;
        for (int i=0; i<amount; i++) {
            do {
                p = new Point(rnd.nextInt(x) + 1, rnd.nextInt(y));
            } while (coin.getPos().equals(p) || snek.getBody().contains(p) || snek.getHead().equals(p));
            obstacles.add(p);
        }
    }

    /**
     * Returns the colour used to draw obstacles.
     */
    public Color getColor() {
        return color;
    }

    /**
     * Returns the list of obstacle positions.
     */
    public ArrayList<Point> getObstacles() {
        return obstacles;
    }

    /**
     * Removes all obstacles from the board.
     */
    public void reset() {
        obstacles.clear();
    }
}