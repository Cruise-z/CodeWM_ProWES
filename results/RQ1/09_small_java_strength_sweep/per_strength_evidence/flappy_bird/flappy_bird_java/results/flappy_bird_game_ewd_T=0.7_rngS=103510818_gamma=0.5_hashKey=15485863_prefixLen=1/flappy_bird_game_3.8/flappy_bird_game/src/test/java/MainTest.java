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

        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        game.flap(); // A04 = public void flap()
        game.tick(); // A05 = public void tick()

        assertEquals(-4, game.getVy()); // A08 = public int getVy()
        assertEquals(46, game.getBirdY()); // A07 = public int getBirdY()
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
        game.tick(); // A05 = public void tick()

        assertTrue(game.isGameOver()); // A10 = public boolean isGameOver()
        assertEquals(51, game.getBirdY()); // A07 = public int getBirdY()
        assertEquals(5, game.getBirdX()); // A06 = public int getBirdX()
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // A11 = public void addPipeAt(int x, int gapStart, int gapEnd)

        game.tick(); // A05 = public void tick()
        assertEquals(0, game.getScore()); // A09 = public int getScore()

        game.tick(); // A05 = public void tick()
        assertEquals(1, game.getScore()); // A09 = public int getScore()
        assertFalse(game.isGameOver()); // A10 = public boolean isGameOver()
        assertEquals(53, game.getBirdY()); // A07 = public int getBirdY()
    }
}