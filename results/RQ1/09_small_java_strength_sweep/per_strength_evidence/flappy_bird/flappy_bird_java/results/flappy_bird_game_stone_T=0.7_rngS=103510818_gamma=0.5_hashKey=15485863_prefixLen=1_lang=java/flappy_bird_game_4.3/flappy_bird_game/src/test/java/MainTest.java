import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(Main.Game.BIRD_X, game.getBirdX());
        assertEquals(Main.Game.DEFAULT_BIRD_Y, game.getBirdY());
        assertEquals(Main.Game.DEFAULT_VY, game.getVy());
        assertEquals(Main.Game.DEFAULT_SCORE, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver());
        assertEquals(5, game.getBirdX());
        assertEquals(51, game.getBirdY());
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick, birdY = 51, score = 0
        assertEquals(5, game.getScore());
        assertFalse(game.isGameOver()); // game should not be over yet

        game.tick(); // Second tick, birdY = 53, score = 1
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver()); // game should still not be over
    }
}