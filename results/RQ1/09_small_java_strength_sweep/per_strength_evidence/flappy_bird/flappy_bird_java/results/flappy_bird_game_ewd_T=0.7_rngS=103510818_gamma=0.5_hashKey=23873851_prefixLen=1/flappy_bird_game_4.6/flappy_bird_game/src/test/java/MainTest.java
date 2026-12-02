import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[0]); // Simply check if main exists and runs without errors.
        game = new Main.Game();
        assertEquals(5, game.getBirdX(), "Initial bird X position should be 5");
        assertEquals(50, game.getBirdY(), "Initial bird Y position should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial game over state should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game = new Main.Game();
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "Vertical velocity after one flap and one tick should be -4");
        assertEquals(46, game.getBirdY(), "Bird Y position after one flap and one tick should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over when the bird collides with a pipe");
        assertEquals(5, game.getBirdX(), "Bird X position should remain 5");
        assertEquals(51, game.getBirdY(), "Bird Y position should be 51 after the tick");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "Score should be 1 after the trailing edge crosses the bird");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(53, game.getBirdY(), "Bird Y position should progress from 50 to 51 to 53");
    }
}