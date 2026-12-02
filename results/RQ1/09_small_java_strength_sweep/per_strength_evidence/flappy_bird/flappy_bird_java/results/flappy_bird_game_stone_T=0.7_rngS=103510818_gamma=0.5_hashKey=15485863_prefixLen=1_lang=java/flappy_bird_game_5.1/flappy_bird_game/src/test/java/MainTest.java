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

    // Test main method returns and initial state
    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    // Test flap and tick mechanics
    @Test
    public void testFlapPhysics() {
        game.flaP(); // A04
        game.tick(); // A05
        assertEquals(-4, game.getVy());  // vy = -5 initially, after one tick gravity increases vy by 1
        assertEquals(46, game.getBirdY());  // Initial y = 50, after one tick birdY = 50 + vy (-5)
    }

    // Test collision mechanics with pipe
    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // A11
        game.tick(); // A05
        assertTrue(game.isGameOver());  // A10
        assertEquals(5, game.getBirdX());  // A06
        assertEquals(51, game.getBirdY());  // A07
    }

    // Test scoring when pipe crosses bird
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // A11
        game.tick(); // A05
        game.tick(); // A05
        assertEquals(1, game.getScore());  // A09
        assertFalse(game.isGameOver());  // A10
        assertEquals(52, game.getBirdY());  // A07
        assertEquals(5, game.getPipeCount());
    }
}