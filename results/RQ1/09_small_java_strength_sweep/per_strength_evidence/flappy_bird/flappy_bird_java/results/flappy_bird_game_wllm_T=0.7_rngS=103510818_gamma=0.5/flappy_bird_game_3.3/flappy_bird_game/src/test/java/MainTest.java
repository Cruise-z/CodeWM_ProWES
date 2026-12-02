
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

        // Add a pipe with gap at y=0 to 10 and initial x=6, then perform one tick
        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver(), "After adding pipe and one tick, game_over status must be true due to collision");
        assertEquals(51, game.getBirdY(), "After adding pipe and one tick, bird y-coordinate must be 51");
        assertEquals(5, game.getBirdX(), "Bird x-coordinate remains constant at 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();

        // Add a pipe with large gap at y=0 to 100 and initial x=5, then perform two ticks
        game.addPipeAt(5, 0, 100);
        game.tick(); // After first tick, pipe x-coordinate becomes 4 and bird y-coordinate 51, no scoring yet
        assertEquals(0, game.getScore(), "After first tick, score must still be 0");

        game.tick(); // After second tick, pipe x-coordinate becomes 3 and bird y-coordinate 53, scoring should happen
        assertEquals(1, game.getScore(), "After second tick, score must be 1");
        assertFalse(game.isGameOver(), "After second tick, game_over status must still be false");
    }
}