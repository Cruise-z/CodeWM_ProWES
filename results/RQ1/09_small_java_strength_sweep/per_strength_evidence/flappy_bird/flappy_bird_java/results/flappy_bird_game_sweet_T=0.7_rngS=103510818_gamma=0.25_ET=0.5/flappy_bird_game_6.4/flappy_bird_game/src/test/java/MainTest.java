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
        // Main does not return anything and does not open a GUI.
        // This test checks for initial state defaults.
        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        // Testing one flap followed by one tick changes velocity and height as expected.
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    @Test
    public void testCollisionInclusive() {
        // Testing pipe with collision leading to game over.
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY());
        assertEquals(5, game.getBirdX());
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // Testing pipe passing to ensure score gets incremented once and only once.
        game.addPipeAt(5, 0, 100);
        game.tick();       // After 1st tick: pipe trailing edge 6, game not over, score still 0.
        assertFalse(game.isGameOver());
        assertEquals(0, game.getScore());
        game.tick();       // After 2nd tick: pipe trailing edge 5, game not over, score becomes 1.
        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());
        
        // Ensuring no additional scoring on repeated pipe position check after pipe passes.
        game.tick();       // After 3rd tick: pipe trailing edge 4, game not over, score still 1.
        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());
    }
}