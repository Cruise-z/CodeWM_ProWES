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
        Main.main(new String[]{});
        Game initialGame = new Game();
        assertEquals(5, initialGame.getBirdX());
        assertEquals(50, initialGame.getBirdY());
        assertEquals(0, initialGame.getVy());
        assertEquals(0, initialGame.getScore());
        assertFalse(initialGame.isGameOver());
        assertEquals(0, initialGame.getPipeCount());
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
        assertEquals(51, game.getBirdY());
        assertEquals(5, game.getBirdX());
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(51, game.getBirdY());
        game.tick();
        assertEquals(1, game.getScore()); // score does not increase after the first cross
        assertFalse(game.isGameOver());
        assertEquals(53, game.getBirdY());
    }
}