import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        // Main.main does not return anything and does not open a GUI.
        // It initializes and demonstrates a Game, which we confirm via a new Game instance.
        assertEquals(5, game.getBirdX());           // A06 = public int getBirdX()
        assertEquals(50, game.getBirdY());          // A07 = public int getBirdY()
        assertEquals(0, game.getVy());            // A08 = public int getVy()
        assertEquals(0, game.getScore());           // A09 = public int getScore()
        assertFalse(game.isGameOver());             // A10 = public boolean isGameOver()
        assertEquals(0, game.getPipeCount());       // A12 = public int getPipeCount()
    }

    @Test
    public void testFlapPhysics() {
        game.flap();                                  // A04 = public void flap()
        game.tick();                                  // A05 = public void tick()
        assertEquals(-4, game.getVy());               // A08 = public int getVy()
        assertEquals(46, game.getBirdY());            // A07 = public int getBirdY()
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);                      // A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
        game.tick();                                  // A05 = public void tick()
        assertTrue(game.isGameOver());                    // A10 = public boolean isGameOver()
        assertEquals(51, game.getBirdY());            // A07 = public int getBirdY()
        assertEquals(5, game.getBirdX());             // A06 = public int getBirdX()
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);                      // A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
        game.tick();                                  // A05 = public void tick()
        assertFalse(game.isGameOver());                   // A10 = public boolean isGameOver()
        assertEquals(0, game.getScore());               // A09 = public int getScore()
        assertEquals(51, game.getBirdY());            // A07 = public int getBirdY()
        game.tick();                                  // A05 = public void tick()
        assertFalse(game.isGameOver());                   // A10 = public boolean isGameOver()
        assertEquals(1, game.getScore());               // A09 = public int getScore()
        assertEquals(53, game.getBirdY());            // A07 = public int getBirdY()
    }
}