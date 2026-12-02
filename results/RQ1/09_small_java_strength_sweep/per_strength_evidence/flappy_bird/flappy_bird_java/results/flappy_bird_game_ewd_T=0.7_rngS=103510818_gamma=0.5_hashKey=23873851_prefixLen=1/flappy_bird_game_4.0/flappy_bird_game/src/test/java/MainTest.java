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
        assertEquals(5, game.getBirdX(), "Bird's x-coordinate should be fixed as 5");
        assertEquals(50, game.getBirdY(), "Initial y-coordinate of bird should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity of bird should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial game state should not be game over");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "Vertical velocity after one flap and one tick should be -4");
        assertEquals(46, game.getBirdY(), "Bird's Y position after one flap and one tick should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over when bird overlaps with a pipe outside the gap");
        assertEquals(5, game.getBirdY(), "Bird's Y position should be 50 after one tick (gravity +1)");
        assertEquals(5, game.getBirdX(), "Bird's x-coordinate should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "Score should be incremented by 1 after the trailing edge crosses the bird");
        assertFalse(game.isGameOver(), "Game should not be over when bird passes through gap");
        assertEquals(53, game.getBirdY(), "Bird's Y position should progress as expected: 50 -> 51 -> 53");
    }
}