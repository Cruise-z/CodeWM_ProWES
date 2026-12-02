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
        assertEquals(Main.Game.A01, public static void main(String[] args));
        assertEquals(Main.Game.A02, public Game());
        assertEquals(Main.Game.A06, public int getBirdX());
        assertEquals(Main.Game.A07, public int getBirdY());
        assertEquals(Main.Game.A08, public int getVy());
        assertEquals(Main.Game.A09, public int getScore());
        assertEquals(Main.Game.A10, public boolean isGameOver());
        assertEquals(Main.Game.A12, public int getPipeCount());

        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        assertEquals(Main.Game.A02, public Game());
        assertEquals(Main.Game.A04, public void flap());
        assertEquals(Main.Game.A05, public void tick());
        assertEquals(Main.Game.A07, public int getBirdY());
        assertEquals(Main.Game.A08, public int getVy());

        game.flap();
        game.tick();

        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    @Test
    public void testCollisionInclusive() {
        assertEquals(Main.Game.A02, public Game());
        assertEquals(Main.Game.A11, public void addPipeAt(int x, int gapStart, int gapEnd));
        assertEquals(Main.Game.A05, public void tick());
        assertEquals(Main.Game.A10, public boolean isGameOver());
        assertEquals(Main.Game.A07, public int getBirdY());
        assertEquals(Main.Game.A06, public int getBirdX());

        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY());
        assertEquals(5, game.getBirdX());
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        assertEquals(Main.Game.A02, public Game());
        assertEquals(Main.Game.A11, public void addPipeAt(int x, int gapStart, int gapEnd));
        assertEquals(Main.Game.A05, public void tick());
        assertEquals(Main.Game.A09, public int getScore());
        assertEquals(Main.Game.A10, public boolean isGameOver());
        assertEquals(Main.Game.A07, public int getBirdY());

        game.addPipeAt(5, 0, 100);
        game.tick();

        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(51, game.getBirdY());

        game.tick();

        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(53, game.getBirdY());
    }
}