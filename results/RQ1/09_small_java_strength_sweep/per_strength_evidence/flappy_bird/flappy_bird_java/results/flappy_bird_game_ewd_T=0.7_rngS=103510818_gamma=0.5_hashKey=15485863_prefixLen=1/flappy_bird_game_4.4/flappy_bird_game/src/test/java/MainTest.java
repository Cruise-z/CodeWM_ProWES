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
        assertEquals(Main.Game.A01, game);
        assertEquals(Main.Game.A02, game);
        assertEquals(Main.Game.A06, game);
        assertEquals(Main.Game.A07, game);
        assertEquals(Main.Game.A08, game);
        assertEquals(Main.Game.A09, game);
        assertEquals(Main.Game.A10, game);
        assertEquals(Main.Game.A12, game);

        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        game.flap(); // A04
        game.tick(); // A05

        assertEquals(-4, game.getVy()); // A08
        assertEquals(46, game.getBirdY()); // A07
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // A11
        game.tick(); // A05

        assertTrue(game.isGameOver()); // A10
        assertEquals(51, game.getBirdY()); // A07
        assertEquals(5, game.getBirdX()); // A06
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // A11
        game.tick(); // A05
        game.tick(); // A05

        assertEquals(1, game.getScore()); // A09
        assertFalse(game.isGameOver()); // A10
        assertEquals(53, game.getBirdY()); // A07
    }
}