
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(Main.Game.BIRD_X, game.getBirdX());
        assertEquals(Main.Game.INITIAL_BIRD_Y, game.getBirdY());
        assertEquals(Main.Game.INITIAL_VY, game.getVy());
        assertEquals(Main.Game.INITIAL_SCORE, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy());
        assertEquals(Main.Game.INITIAL_BIRD_Y + Main.Game.GRAVITY - 5, game.getBirdY());
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver());
        assertEquals(Main.Game.INITIAL_BIRD_Y + Main.Game.GRAVITY, game.getBirdY());
        assertEquals(Main.Game.BIRD_X, game.getBirdX());
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick(); // first tick, score should remain 0
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());

        game.tick(); // second tick, score should be 1 as the bird passes the pipe
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(Main.Game.INITIAL_BIRD_Y + Main.Game.GRAVITY * 2, game.getBirdY());
    }
}