
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{"args'});
        Main.Game game = new Main.Game();
        assertEquals(5, game.getBirdX());           // A06 = public int getBirdX()
        assertEquals(50, game.getBirdY());          // A07 = public int getBirdY()
        assertEquals(0, game.getVy());            // A08 = public int getVy()
        assertEquals(0, game.getScore());           // A09 = public int getScore()
        assertFalse(game.isGameOver());             // A10 = public boolean isGameOver()
        assertEquals(0, game.getPipeCount());       // A12 = public int getPipeCount()
    }

    @Test
    public void testFlapPhysics() {
        Main.Game game = new Main.Game();
        game.flap();                               // A04 = public void flap()
        game.tick();                               // A05 = public void tick()
        assertEquals(-4, game.getVy());            // A08 = public int getVy()
        assertEquals(46, game.getBirdY());           // A07 = public int getBirdY()
    }

    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);                  // A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
        game.tick();                               // A05 = public void tick()
        assertTrue(game.isGameOver());               // A10 = public boolean isGameOver()
        assertEquals(51, game.getBirdY());           // A07 = public int getBirdY()
        assertEquals(5, game.getBirdX());            // A06 = public int getBirdX()
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);                 // A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
        game.tick();                               // A05 = public void tick()
        assertFalse(game.isGameOver());              // A10 = public boolean isGameOver()
        assertEquals(0, game.getScore());            // A09 = public int getScore()
       游戏YassertEquals(51, game.getBirdY());           // A07 = public int getBirdY();
        game.tick();                               // A05 = public void tick()
        assertFalse(game.isGameOver());              // A10 = public boolean isGameOver()
        assertEquals(1, game.getScore());            // A09 = public int getScore()
        assertEquals(53, game.getBirdY());           // A07 = public int getBirdY();
    }
}