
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

        // Perform one flap and one tick
        game.flap();
        game.tick();

        assertEquals(-4, game.getVy(), "After flap and one tick, vertical velocity must be -4");
        assertEquals(46, game.getBirdY(), "After flap and one tick, bird y-coordinate must be 46");
    }

    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();

        // Add a pipe with gap at y=0 to 10 and initial x at 6
        game.addPipeAt(6, 0, 10);
        // Perform one tick
        game.tick();

        assertTrue(game.isGameOver(), "After adding a pipe and moving it to x=5, game_over status must be true due to collision");
        assertEquals(51, game.getBirdY(), "After tick, bird y-coordinate must be 51");
        assertEquals(5, game.getBirdX(), "Bird x-coordinate must still be 5 after collision");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();

        // Add a pipe with gap at y=0 to 100 and initial x at 5
        game.addPipeAt(5, 0, 100);
        // Perform two ticks
        game.tick(); // After first tick, trailing edge is 6, score should remain 0
        game.tick(); // After second tick, trailing edge is 5, score should be 1, game_over must be false

        assertEquals(1, game.getScore(), "After two ticks, score should be 1");
        assertFalse(game.isGameOver(), "After two ticks, game_over status must still be false");
        assertEquals(51, game.getBirdY(), "After first tick, bird y-coordinate must be 51");
        assertEquals(53, game.getBirdY(), "After second tick, bird y-coordinate must be 53");
    }
}