package com.comp2042;

import java.util.Random;
/**
 * A Factory class responsible for creating different types of Coin objects.
 * This decouples the coin generation logic from the GameController.
 */
public class CoinFactory {

    private static final Random random = new Random();

    /**
     * Creates a coin for the current game state, choosing a random type when power-ups are on.
     */
    public static Coin createCoin(Game game, Snake snek, Obstacle obstacle) {
        int width = game.getWidth();
        int height = game.getHeight();

        if (!game.isPowerUp()) {
            return new Coin(width, height, snek, obstacle);
        }

        int ran = random.nextInt(12);

        switch (ran) {
            case 1:
                return new GoldCoin(width, height, snek, obstacle);
            case 2:
                return new RainbowCoin(width, height, snek, obstacle);
            case 3:
                return new BlueCoin(width, height, snek, obstacle);
            case 4:
                // Silver coin adds obstacles, so only spawn it when there are none yet
                if (obstacle.getObstacles().isEmpty()) {
                    return new SilverCoin(width, height, snek, obstacle);
                }
                return new Coin(width, height, snek, obstacle);
            default:
                return new Coin(width, height, snek, obstacle);
        }
    }
}
