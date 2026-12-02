import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        Main.Game game = new Main.Game(); // Initialize Game to test initial state
        assertFalse(game.isGameOver());
        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        Main.Game game = new Main.Game(); // Initialize Game to test flap physics
        game.flap(); // Apply flap
        game.tick(); // Apply one tick
        assertFalse(game.isGameOver());
        assertEquals(5, game.getBirdX());
        assertEquals(46, game.getBirdY());
        assertEquals(-4, game.getVy());
    }

    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game(); // Initialize Game to test collision
        game.addPipeAt(6, 0, 10); // Add a pipe at x=6 with gap 0-10
        game.tick(); // Apply one tick
        assertTrue(game.isGameOver());
        assertEquals(5, game.getBirdX());
        assertEquals(51, game.getBirdY());
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game(); // Initialize Game to test scoring
        game.addPipeAt(5, 0, 100); // Add a pipe at x=5 with gap 0-100
        game.tick(); // Apply first tick
        assertFalse(game.isGameOver());
        assertEquals(1, game.getBirdX());
        assertEquals(1, game.getBirdY());
        assertEquals(1, game.getVy());

        game.tick(); // Apply second tick
        assertFalse(game.isGameOver());
        assertEquals(1, game.getBirdX());
        assertEquals(1, game.getBirdY());
        assertEquals(1, game.getVy());

        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());

        game.tick();
        assertFalse(game.isGameOver());
        assertEquals(1, game.getBirdX());
        assertEquals(1, game.getBirdY());
        assertEquals(1, game.getVy());

        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());

    }
}