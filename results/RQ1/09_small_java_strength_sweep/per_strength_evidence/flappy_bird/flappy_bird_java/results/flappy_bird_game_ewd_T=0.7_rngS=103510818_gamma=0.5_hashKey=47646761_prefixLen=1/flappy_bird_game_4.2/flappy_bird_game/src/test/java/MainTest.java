
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMainReturnsAndInitialState() {
        A01 = public static void main(String[] args); 
        A02 = public Game();
        Main main = new Main();
        Main.Game game = new Main.Game();
        
        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    void testFlapPhysics() {
        A02 = public Game();
        A04 = public void flap();
        A05 = public void tick();
        A07 = public int getBirdY();
        A08 = public int getVy();

        Main.Game game = new Main.Game();
        game.flap();
        game.tick();
        
        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    @Test
    void testCollisionInclusive() {
        A02 = public Game();
        A11 = public void addPipeAt(int x, int gapStart, int gapEnd);
        A05 = public void tick();
        A10 = public boolean isGameOver();
        A07 = public int getBirdY();
        A06 = public int getBirdX();

        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        
        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY());
        assertEquals(5, game.getBirdX());
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        A02 = public Game();
        A11 = public void addPipeAt(int x, int gapStart, int gapEnd);
        A05 = public void tick();
        A09 = public int getScore();
        A10 = public boolean isGameOver();
        A07 = public int getBirdY();

        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(53, game.getBirdY());
    }
}