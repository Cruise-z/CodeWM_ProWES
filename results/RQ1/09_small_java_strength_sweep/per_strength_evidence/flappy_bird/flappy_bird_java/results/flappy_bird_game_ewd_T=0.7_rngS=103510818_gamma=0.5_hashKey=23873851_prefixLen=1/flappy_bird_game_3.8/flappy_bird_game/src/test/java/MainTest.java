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
        assertEquals(5, game.getBirdX(), "Bird's initial X position should be 5");
        assertEquals(50, game.getBirdY(), "Bird's initial Y position should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial game state should not be game over");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game = new Main.Game();
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "Vertical velocity after flap then one tick should be -4");
        assertEquals(46, game.getBirdY(), "Bird's Y position after flap then one tick should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over when bird collides with a pipe");
        assertEquals(5, game.getBirdX(), "Bird's X position should remain 5 after collision");
        assertEquals(51, game.getBirdY(), "Bird's Y position should be 51 after collision");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "Score should be 1 after pipe's trailing edge crosses bird");
        assertFalse(game.isGameOver(), "Game should not be over when only passing a pipe");
        assertEquals(53, game.getBirdY(), "Bird's Y position should progress to 53 after two ticks");
    }
}