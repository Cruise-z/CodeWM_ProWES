
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{}); // Ensure it runs without exceptions or side effects
        Main.Game game = new Main.Game();

        assertEquals(5, game.getBirdX(), "Initial bird x-coordinate must be 5");
        assertEquals(50, game.getBirdY(), "Initial bird y-coordinate must be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity must be 0");
        assertEquals(0, game.getScore(), "Initial score must be 0");
        assertFalse(game.isGameOver(), "Initial game_over status must be false");
        assertEquals(0, game.getPipeCount(), "Initial number of pipes must be 0");
    }

    @Test
    public void testFlapPhysics() {
        Main.Game game = new Main.Game();

        game.flap();
        assertEquals(-5, game.getVy(), "After flap, vertical velocity must be -5");

        game.tick();
        assertEquals(-4, game.getVy(), "After tick, vertical velocity must decrease by 1");
        assertEquals(46, game.getBirdY(), "After tick, bird y-coordinate must adjust according to gravity and flap");
    }

    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();

        // Adding a pipe with x=6, gap=[0,10]
        game.addPipeAt(6, 0, 10);
        assertEquals(1, game.getPipeCount(), "There should be 1 pipe after adding one");

        // Move the pipe to x=5, which will collide with the bird
        game.tick();
        assertTrue(game.isGameOver(), "The game should be over after collision");
        assertEquals(51, game.getBirdY(), "Bird y-coordinate after collision must be 51");
        assertEquals(5, game.getBirdX(), "Bird x-coordinate must be 5 after collision");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();

        // Adding a pipe with x=5, gap=[0,100]
        game.addPipeAt(5, 0, 100);
        assertEquals(1, game.getPipeCount(), "There should be 1 pipe after adding one");

        // After first tick, trailing edge should be 6, so no score yet
        game.tick();
        assertEquals(0, game.getScore(), "Score must not increase after first tick");

        // After second tick, trailing edge should be 5, so score should increase by 1
        game.tick();
        assertEquals(1, game.getScore(), "Score must increase by 1 after second tick");
        assertFalse(game.isGameOver(), "The game should continue after pipe passes");
        assertEquals(51, game.getBirdY(), "Bird y-coordinate after first tick must be 51");
        assertEquals(53, game.getBirdY(), "Bird y-coordinate after second tick must be 53");
    }
}