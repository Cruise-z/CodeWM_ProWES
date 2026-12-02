import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(A06 = Main.Game | public int getBirdX(), 5, game.getBirdX());
        assertEquals(A07 = Main.Game | public int getBirdY(), 50, game.getBirdY());
        assertEquals(A08 = Main.Game | public int getVy(), 0, game.getVy());
        assertEquals(A09 = Main.Game | public int getScore(), 0, game.getScore());
        assertFalse(A10 = Main.Game | public boolean isGameOver(), game.isGameOver());
        assertEquals(A12 = Main.Game | public int getPipeCount(), 0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        assertEquals(A02 = Main.Game | public Game(), 0, game.getVy());

        // A04 = Main.Game | public void flap()
        game.flap();
        assertEquals(A04 = Main.Game | public void flap(), -5, game.getVy());

        // A05 = Main.Game | public void tick()
        game.tick();
        assertEquals(A05 = Main.Game | public void tick(), -4, game.getVy());
        assertEquals(A05 = Main.Game | public void tick(), 46, game.getBirdY());
    }

    @Test
    public void testCollisionInclusive() {
        // A02 = Main.Game | public Game()
        // A11 = Main.Game | public void addPipeAt(int x, int gapStart, int gapEnd)
        game.addPipeAt(6, 0, 10);
        assertEquals(A12 = Main.Game | public int getPipeCount(), 1, game.getPipeCount());

        // A05 = Main.Game | public void tick()
        game.tick();
        assertTrue(A10 = Main.Game | public boolean isGameOver(), game.isGameOver());
        assertEquals(A06 = Main.Game | public int getBirdX(), 5, game.getBirdX());
        assertEquals(A07 = Main.Game | public int getBirdY(), 51, game.getBirdY());
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // A02 = Main.Game | public Game()
        // A11 = Main.Game | public void addPipeAt(int x, int gapStart, int gapEnd)
        game.addPipeAt(5, 0, 100);
        assertEquals(A12 = Main.Game | public int getPipeCount(), 1, game.getPipeCount());

        // A05 = Main.Game | public void tick()
        // After first tick: pipe x = 4; score should be 0; bird y should be 51; game not over
        game.tick();
        assertEquals(A09 = Main.Game | public int getScore(), 0, game.getScore());
        assertEquals(A06 = Main.Game | public int getBirdX(), 5, game.getBirdX());
        assertEquals(A07 = Main.Game | public int getBirdY(), 51, game.getBirdY());
        assertFalse(A10 = Main.Game | public boolean isGameOver(), game.isGameOver());

        // After second tick: pipe x = 3; score should be 1; bird y should be 53; game not over
        game.tick();
        assertEquals(A09 = Main.Game | public int getScore(), 1, game.getScore());
        assertEquals(A06 = Main.Game | public int getBirdX(), 5, game.getBirdX());
        assertEquals(A07 = Main.Game | public int getBirdY(), 53, game.getBirdY());
        assertFalse(A10 = Main.Game | public boolean isGameOver(), game.isGameOver());
    }
}