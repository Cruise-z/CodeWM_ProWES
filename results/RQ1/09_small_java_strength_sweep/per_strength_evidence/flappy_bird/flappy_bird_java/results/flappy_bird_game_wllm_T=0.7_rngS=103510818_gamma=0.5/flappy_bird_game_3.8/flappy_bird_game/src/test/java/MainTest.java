import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainReturnsAndInitialState() {
        Main.Game game = new Main.Game();
        assertEquals(Main.Game.PIPE_WIDTH, 2, "Pipe width should be 2");
        assertEquals(Main.Game.SPEED, 1, "Speed should be 1");
        assertEquals(game.getBirdX(), 5, "Initial bird x should be 5");
        assertEquals(game.getBirdY(), 50, "Initial bird y should be 50");
        assertEquals(game.getVy(), 0, "Initial vertical velocity should be 0");
        assertEquals(game.getScore(), 0, "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initially game over should be false");
        assertEquals(game.getPipeCount(), 0, "Initial number of pipes should be 0");
    }

    @Test
    void testFlapPhysics() {
        Main.Game game = new Main.Game();
        game.flap();
        assertEquals(game.getVy(), -5, "Velocity after flap should be -5");
        game.tick();
        assertEquals(game.getVy(), -4, "Velocity after first tick should be -4");
        assertEquals(game.getBirdY(), 46, "Bird Y after first tick should be 46");
    }

    @Test
    void testCollisionInclusive() {
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        assertEquals(game.getPipeCount(), 1, "Number of pipes should be 1 after adding one pipe");
        game.tick();
        assertTrue(game.isGameOver(), "Game over should be true after collision");
        assertEquals(game.getBirdY(), 51, "Bird Y should be 51 after collision");
        assertEquals(game.getBirdX(), 5, "Bird X should be 5 after collision");
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        assertEquals(game.getPipeCount(), 1, "Number of pipes should be 1 after adding one pipe");
        game.tick(); // After first tick, trailing edge is 6, score should remain 0
        assertEquals(game.getScore(), 0, "Score after first tick should be 0");
        assertEquals(game.getBirdY(), 51, "Bird Y should be 51 after first tick");

        game.tick(); // After second tick, trailing edge is 5, score should be 1, game over should be false
        assertEquals(game.getScore(), 1, "Score after second tick should be 1");
        assertFalse(game.isGameOver(), "Game over should be false after passing the pipe");
        assertEquals(game.getBirdY(), 53, "Bird Y should be 53 after second tick");
    }
}