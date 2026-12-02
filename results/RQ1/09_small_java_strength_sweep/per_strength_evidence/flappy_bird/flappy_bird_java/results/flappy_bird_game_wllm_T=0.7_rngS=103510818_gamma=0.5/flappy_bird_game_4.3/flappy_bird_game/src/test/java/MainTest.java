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
        game.tick(); // One tick to collide with the pipe

        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY()); // Position after collision
        assertEquals(5, game.getBirdX()); // Fixed X-coordinate of bird
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();

        game.addPipeAt(5, 0, 100);
        game.tick(); // Pipe is partially past bird
        assertEquals(0, game.getScore()); // No score yet

        game.tick(); // Pipe is fully past bird
        assertEquals(1, game.getScore()); // One score point added
        assertFalse(game.isGameOver());
        assertEquals(51, game.getBirdY()); // Position after first tick
        assertEquals(53, game.getBirdY()); // Position after second tick
    }
}