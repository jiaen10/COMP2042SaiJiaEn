package com.comp2042;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameTest {

    private Game game;

    @BeforeEach
    public void setUp() {
        game = new Game(20, 20, true, 'N');
    }

    @Test
    public void testInitialScoreIsZero() {
        assertEquals(0, game.getScorePoints(), "Initial score should be 0");
    }

    // THIS IS THE METHOD YOU NEED TO REPLACE
    @Test
    public void testScoreIncreases() {
        // Test the addPoints method
        game.addPoints(15);
        assertEquals(15, game.getScorePoints(), "Score points should increase by 15");
    }

    @Test
    public void testGameNotWonInitially() {
        assertFalse(game.gameWon(), "Game should not be won at the start");
    }

    @Test
    public void testScoreManagerSaving() {
        // Delete the high score file before testing to ensure a clean slate
        java.io.File file = new java.io.File("highscore.txt");
        if (file.exists()) {
            file.delete();
        }

        // Save a high score
        ScoreManager.saveHighScore(100);
        assertEquals(100, ScoreManager.getHighScore(), "High score should be saved as 100");

        // Try to save a lower score (it shouldn't overwrite the 100)
        ScoreManager.saveHighScore(50);
        assertEquals(100, ScoreManager.getHighScore(), "Lower score should not overwrite high score");

        // Save a new higher score
        ScoreManager.saveHighScore(150);
        assertEquals(150, ScoreManager.getHighScore(), "High score should update to 150");
    }
}