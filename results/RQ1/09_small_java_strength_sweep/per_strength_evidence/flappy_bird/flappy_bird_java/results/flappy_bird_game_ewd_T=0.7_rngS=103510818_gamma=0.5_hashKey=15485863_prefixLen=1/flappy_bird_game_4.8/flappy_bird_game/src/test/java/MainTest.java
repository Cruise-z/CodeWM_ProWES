// Import JUnit5 libraries
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Import classes from Main.java
import Main.Game;

// Import assertions from JUnit5 libraries
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class MainTest {
    // Declare an instance of Game class
    private Game game;

    // Initialize the game before each test method runs
    @BeforeEach
    public void setup() {
        game = new Game();
    }

    // Test the main method returns and initial state
    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    // Test flap and one tick produces expected vy and birdY
    @Test
    public void testFlapPhysics() {
        game.flap(); // vy = -5, birdY = 50
        game.tick(); // vy = -4, birdY = 46
        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    // Test collision: adding a pipe then one tick results in game over
    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe at x = 6, gap from y = 0 to y = 10
        game.tick(); // Pipe at x = 5, birdY = 51 -> birdX = 5, birdY = 51 overlaps pipe
        assertTrue(game.isGameOver()); // Outside the gap [0, 10] results in game over
        assertEquals(5, game.getBirdX());
        assertEquals(51, game.getBirdY());
    }

    // Test scoring when pipe's trailing edge equals birdX and scoring is performed once
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe at x = 5, gap from y = 0 to y = 100
        game.tick(); // Pipe at x = 4, score stays 0
        assertFalse(game.isGameOver()); // Safe passage through pipe
        assertEquals(5, game.getScore());
        
        game.tick(); // Pipe at x = 3, score increments to 1
        assertFalse(game.isGameOver()); // Safe passage through pipe
        assertEquals(1, game.getScore());
    }
}