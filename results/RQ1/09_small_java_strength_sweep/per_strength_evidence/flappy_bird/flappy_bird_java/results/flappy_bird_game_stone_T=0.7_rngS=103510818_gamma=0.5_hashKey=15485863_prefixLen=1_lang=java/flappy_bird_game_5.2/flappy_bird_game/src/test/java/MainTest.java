// Import JUnit5 libraries
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Class for JUnit tests
public class MainTest {

    // Declare an instance of Game for testing
    private Main.Game game;

    // Initialize a new game before each test
    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    // Test main function returns and initial state
    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "Bird X should be 5");
        assertEquals(50, game.getBirdY(), "Bird Y should be 50");
        assertEquals(0, game.getVy(), "Bird velocity Y should be 0");
        assertEquals(0, game.getScore(), "Score should be 0");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(0, game.getPipeCount(), "Pipe count should be 0");
    }

    // Test flap physics
    @Test
    public void testFlapPhysics() {
        game.flaP();
        game.tick();

        assertEquals(-4, game.getVy(), "After flapping and one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After flapping and one tick, birdY should be 46");
    }

    // Test collision inclusion
    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver(), "After adding a pipe and one tick, game should be over due to collision");
        assertEquals(5, game.getBirdX(), "Bird X should be 5 after collision check");
        assertEquals(51, game.getBirdY(), "Bird Y should be 51 after collision check");
    }

    // Test scoring when pipe's trailing edge crosses birdX
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();

        assertEquals(1, game.getScore(), "After two ticks, score should be 1 due to bird passing through pipe");
        assertFalse(game.isGameOver(), "After passing through pipe, game should not be over");
        assertEquals(53, game.getBirdY(), "Bird Y after two ticks should be 53");
    }
}