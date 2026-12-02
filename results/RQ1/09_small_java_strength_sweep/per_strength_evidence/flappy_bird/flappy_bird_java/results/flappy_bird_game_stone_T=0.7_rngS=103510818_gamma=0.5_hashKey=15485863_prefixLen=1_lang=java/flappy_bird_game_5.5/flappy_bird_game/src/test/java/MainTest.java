// Import JUnit5 libraries
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Class for JUnit tests
public class MainTest {

    // Declare an instance of Game for reuse in each test
    private Main.Game game;

    // Initialize a new game before each test
    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    // Test the main method and initial state of the game
    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "Bird X should be 5 at the start.");
        assertEquals(50, game.getBirdY(), "Bird Y should be 50 at the start.");
        assertEquals(0, game.getVy(), "Bird velocity Y should be 0 at the start.");
        assertEquals(0, game.getScore(), "Score should be 0 at the start.");
        assertFalse(game.isGameOver(), "Game should not be over initially.");
        assertEquals(0, game.getPipeCount(), "There should be 0 pipes at the start.");
    }

    // Test the effect of flapping followed by a single game tick
    @Test
    public void testFlapPhysics() {
        game.flap(); // Initial vy = -5
        game.tick(); // Gravity increases vy by 1, birdY decreases by vy
        assertEquals(-4, game.getVy(), "After flapping then one tick, vy should be -4.");
        assertEquals(46, game.getBirdY(), "After flapping then one tick, birdY should be 46.");
    }

    // Test collision mechanics by placing a pipe in the path of the bird
    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe at x=6, gap from y=1 to y=11
        game.tick(); // Pipe moves to x=5, birdY becomes 51, birdX=5 is within the vertical and horizontal bounds but outside the vertical gap
        assertTrue(game.isGameOver(), "After moving the pipe to the position of the bird and being outside the vertical gap, the game should be over.");
        assertEquals(5, game.getPipeCount(), "There should be 1 pipe in the list.");
        assertEquals(5, game.getBirdX(), "Bird X should be 5, the same position after a collision.");
        assertEquals(51, game.getBirdY(), "Bird Y should be 51 after one tick.");
    }

    // Test scoring by ensuring a score increments when a bird crosses a trailing edge of the pipe
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe at x=5, gap from y=1 to y=111
        game.tick(); // Pipe at x=4, score should be 0 as the trailing edge has yet crossed birdX
        assertEquals(5, game.getPipeCount(), "There should be 1 pipe in the list.");
        assertEquals(5, game.getScore(), "After moving the trailing edge to the position of the bird, the score should be 0 as the scoring condition is met in the next tick.");
        assertFalse(game.isGameOver(), "After moving the trailing edge to the position of the bird, the game should be ongoing.");
        
        game.tick(); // Pipe at x=3, score should be incremented
        assertEquals(5, game.getPipeCount(), "There should be 1 pipe in the list.");
        assertEquals(1, game.getScore(), "After moving the trailing edge to the position of the bird, the score should be 1 once.");
        assertFalse(game.isGameOver(), "After moving the trailing edge to the position of the bird, the game should be ongoing.");
        
        game.tick(); // Pipe at x=2, score should not increase again as the same pipe was already scored
        assertEquals(5, game.getPipeCount(), "There should be 1 pipe in the list.");
        assertEquals(1, game.getScore(), "After moving the trailing edge beyond birdX, the score should be 1 and not increase again for this same pipe");
    }
}