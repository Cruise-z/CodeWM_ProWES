import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "Initial bird X position should be 5");
        assertEquals(50, game.getBirdY(), "Initial bird Y position should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial game over state should be false");
        assertEquals(0, game.getPipeCount(), "Initial number of pipes should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "After flap and one tick, vertical velocity should be -4");
        assertEquals(46, game.getBirdY(), "After flap and one tick, bird Y position should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "After adding a pipe at (6, 0, 10) and one tick, game over should be true");
        assertEquals(51, game.getBirdY(), "After adding a pipe at (6, 0, 10) and one tick, bird Y position should be 51");
        assertEquals(5, game.getBirdX(), "Bird X position should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        assertEquals(0, game.getScore(), "After adding a pipe at (5, 0, 100) and one tick, score should be 0");
        assertFalse(game.isGameOver(), "After adding a pipe at (5, 0, 100) and one tick, game over should be false");
        assertEquals(51, game.getBirdY(), "After adding a pipe at (5, 0, 100) and one tick, bird Y position should be 51");

        game.tick();
        assertEquals(1, game.getScore(), "After adding a pipe at (5, 0, 100) and two ticks, score should be 1");
        assertFalse(game.isGameOver(), "After adding a pipe at (5, 0, 100) and two ticks, game over should be false");
        assertEquals(53, game.getBirdY(), "After adding a pipe at (5, 0, 100) and two ticks, bird Y position should be 53");
    }
}