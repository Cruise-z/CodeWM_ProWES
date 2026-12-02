import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainReturnsAndInitialState() {
        Main.Game game = new Main.Game();

        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    void testFlapPhysics() {
        Main.Game game = new Main.Game();

        game.flap();
        game.tick(); // One tick after flap

        assertEquals(-4, game.getVy()); // Velocity after flap and gravity
        assertEquals(46, game.getBirdY()); // Position after flap and gravity and movement
    }

    @Test
    void testCollisionInclusive() {
        Main.Game game = new Main.Game();

        game.addPipeAt(6, 0, 10);
        game.tick(); // One tick to check for collision

        assertTrue(game.isGameOver(), "gameOver should be true due to collision");
        assertEquals(51, game.getBirdY()); // birdY after collision
        assertEquals(5, game.getBirdX()); // birdX remains constant
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();

        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick to check for scoring preparation
        assertEquals(0, game.getScore(), "Score before trailing edge crosses");

        game.tick(); // Second tick to check for scoring
        assertEquals(1, game.getScore(), "Score after trailing edge crosses");
        assertFalse(game.isGameOver(), "gameOver should be false after scoring");
        assertEquals(51, game.getBirdY()); // birdY after first tick
        assertEquals(53, game.getBirdY()); // birdY after second tick
    }
}