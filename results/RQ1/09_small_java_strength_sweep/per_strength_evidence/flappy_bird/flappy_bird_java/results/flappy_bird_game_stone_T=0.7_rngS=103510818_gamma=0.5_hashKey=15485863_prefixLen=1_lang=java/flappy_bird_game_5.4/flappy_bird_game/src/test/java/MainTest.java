// Import JUnit5 libraries
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Class for JUnit tests
public class MainTest {

    // Declare an instance of Game for test purposes
    private Main.Game game;

    // Initialize the game before each test
    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    // Test the main method to ensure it runs correctly and instantiates a Game without errors
    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "BirdX should be 5 at the start");
        assertEquals(50, game.getBirdY(), "BirdY should be 50 at the start");
        assertEquals(0, game.getVy(), "Bird's Vy should be 0 at the start");
        assertEquals(0, game.getScore(), "Score should be 0 at the start");
        assertFalse(game.isGameOver(), "GameOver should be false at the start");
        assertEquals(0, game.getPipeCount(), "There should be 0 pipes at the start");
    }

    // Test the effect of flapping followed by a single game tick
    @Test
    public void testFlapPhysics() {
        game.flap(); // Initial vy becomes -5
        game.tick(); // Gravity adds 1 to vy (-5 + 1 = -4); Bird moves to y = 50 + (-4) = 46
        assertEquals(-4, game.getVy(), "After a flap and one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After a flap and one tick, birdY should be 46");
    }

    // Test collision mechanics by creating a pipe close to the initial bird location, ticking, and checking for game over
    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe at x=6, gap from y=0 to y=10
        game.tick(); // Pipe's x moves to 5; Bird is now overlapping pipe (x=5) at y=51 which is out of gap range
        assertTrue(game.isGameOver(), "After adding an overlapping pipe and one tick, game should be over");
        assertEquals(5, game.getBirdX(), "BirdX remains 5 at the end");
        assertEquals(51, game.getBirdY(), "BirdY should be 51 at the end");
    }

    // Test scoring when a pipe's trailing edge reaches bird's x-coordinate
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe at x=5, large gap from y=0 to y=100
        game.tick(); // Pipe's x moves to 3; Score doesn't increase as trailing edge is still ahead
        assertEquals(5, game.getScore(), "After adding a safe pipe and one tick, score should be 0");
        assertFalse(game.isGameOver(), "After adding a safe pipe and one tick, game should not be over");
        assertEquals(52, game.getBirdY(), "BirdY should be 52 after one tick");
        game.tick(); // Pipe's x moves to 2; Trailing edge is now 5, equal to birdX; Score increments to 1
        assertEquals(1, game.getScore(), "After two ticks, score should be 1 due to the trailing edge crossing birdX");
        assertFalse(game.isGameOver(), "After two ticks, game should not be over");
        assertEquals(54, game.getBirdY(), "BirdY should progress to 54 after two ticks");
    }
}