
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Test main returns and initial game state
    @Test
    public void testMainReturnsAndInitialState() {
        // Call main to ensure no exceptions and no IO
        Main.main(new String[]{});

        // Create a game instance and verify its initial state
        Main.Game game = new Main.Game();

        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "birdX must be 5");
        assertEquals(50, game.getBirdY(), "birdY must be 50 at start");
        assertEquals(0, game.getVy(), "vy must be 0 at start");
        assertEquals(0, game.getScore(), "Score must be 0 at start");
        assertEquals(false, game.isGameOver(), "Game must not be over at start");
        assertEquals(0, game.getPipeCount(), "Pipe count must be 0 at start");
    }

    // Test flap then one tick physics
    @Test
    public void testFlapPhysics() {
        Main.Game game = new Main.Game();

        // Flap action
        game.flap();
        assertEquals(-5, game.getVy(), "vy must be -5 immediately after flap");

        // Process one tick
        game.tick();
        assertEquals(-4, game.getVy(), "vy must be -4 after one tick");
        assertEquals(46, game.getBirdY(), "birdY must be 46 after one tick");
    }

    // Test inclusive collision detection
    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();

        // Add pipe with gap
        game.addPipeAt(6, 0, 10);

        // Process one tick
        game.tick();

        // Verify collision detection
        assertTrue(game.isGameOver(), "Game must be over due to collision with pipe");
        assertEquals(51, game.getBirdY(), "birdY must be 51 after one tick");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "birdX must be 5 after one tick");
    }

    // Test scoring after trailing edge crosses
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();

        // Add pipe with large safe gap
        game.addPipeAt(5, 0, 100);

        // Process two ticks
        game.tick(); // Trailing edge is 6
        assertEquals(0, game.getScore(), "Score must be 0 after first tick");

        game.tick(); // Trailing edge is 5
        assertEquals(1, game.getScore(), "Score must be 1 after second tick");
        assertEquals(false, game.isGameOver(), "Game must not be over due to scoring");

        // Ensure score is incremented only once
        game.tick(); // Trailing edge is 4
        assertEquals(1, game.getScore(), "Score must remain 1 after subsequent ticks");
        assertEquals(false, game.isGameOver(), "Game must not be over due to subsequent scoring");

        assertEquals(53, game.getBirdY(), "birdY must be 53 after second tick");
    }
}