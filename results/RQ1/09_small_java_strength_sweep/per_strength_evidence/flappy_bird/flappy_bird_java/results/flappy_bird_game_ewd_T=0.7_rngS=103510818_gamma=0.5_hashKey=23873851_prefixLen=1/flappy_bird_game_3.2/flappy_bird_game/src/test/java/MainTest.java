import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[0]); // This should return immediately without throwing any exception
        game = new Main.Game();
        assertEquals(5, game.getBirdX(), "Bird X coordinate should be fixed at 5");
        assertEquals(50, game.getBirdY(), "Initial Bird Y coordinate should be 50");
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
        assertEquals(46, game.getBirdY(), "Bird Y coordinate after one flap and one tick should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over after the bird collides with a pipe");
        assertEquals(51, game.getBirdY(), "Bird Y coordinate after collision should be 51");
        assertEquals(5, game.getBirdX(), "Bird X coordinate should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "Score should be 1 after the trailing edge of the pipe crosses the bird");
        assertFalse(game.isGameOver(), "Game should not be over when the trailing edge crosses the bird safely");
        assertEquals(53, game.getBirdY(), "Bird Y coordinate after two ticks should be 53");
    }
}