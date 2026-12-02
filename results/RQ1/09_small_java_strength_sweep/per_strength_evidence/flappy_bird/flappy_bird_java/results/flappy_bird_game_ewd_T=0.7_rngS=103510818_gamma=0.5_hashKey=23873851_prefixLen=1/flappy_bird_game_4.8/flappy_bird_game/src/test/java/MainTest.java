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
        Main.main(new String[0]); // This should return immediately without throwing any exception
        game = new Main.Game();
        assertEquals(5, game.getBirdX(), "Bird's initial X position should be 5");
        assertEquals(50, game.getBirdY(), "Bird's initial Y position should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity of the bird should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial game state should not be game over");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game = new Main.Game();
        game.flap();  // flap
        game.tick();  // tick
        assertEquals(-4, game.getVy(), "Vertical velocity after one flap then one tick should be -4");
        assertEquals(46, game.getBirdY(), "Bird's Y position after one flap then one tick should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Bird should collide with pipe, game over expected to be true");
        assertEquals(5, game.getBirdY(), "Bird's Y position should be 50 after flapping, then 50 - (-5) + 1 = 56, but collision at x=6, then 6 - 1 = 5, bird overlaps pipe, game over");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "Score should be incremented by 1 after pipe's trailing edge crosses the bird X position");
        assertFalse(game.isGameOver(), "No game over expected when bird passes through gap");
        assertEquals(50, game.getBirdY(), "Bird's Y position should be 50 after the first tick and 50 - (-5) + 1 = 56, but collision not possible as bird passes through gap");
    }
}