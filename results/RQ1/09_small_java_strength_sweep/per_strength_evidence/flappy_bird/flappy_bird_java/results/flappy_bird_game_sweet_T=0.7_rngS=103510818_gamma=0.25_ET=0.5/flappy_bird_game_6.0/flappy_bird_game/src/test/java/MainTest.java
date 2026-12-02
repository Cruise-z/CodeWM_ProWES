import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{});
        Main.Game game = new Main.Game();
        assertEquals(5, game.getBirdX(), "Bird X-coordinate should be 5");
        assertEquals(50, game.getBirdY(), "Initial bird Y-coordinate should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Game should not be over initially");
        assertEquals(0, game.getPipeCount(), "No pipes should be present initially");
    }

    @Test
    public void testFlapPhysics() {
        Main.Game game = new Main.Game();
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "Bird's vertical velocity should be -4 after one flap and one tick");
        assertEquals(46, game.getBirdY(), "Bird's Y-coordinate should be 46 after one flap and one tick");
    }

    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over when bird collides with pipe");
        assertEquals(51, game.getBirdY(), "Bird's Y-coordinate should be 51 after colliding with pipe");
        assertEquals(5, game.getBirdX(), "Bird's X-coordinate should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        assertFalse(game.isGameOver(), "Game should not be over when pipe passes bird");
        assertEquals(0, game.getScore(), "Score should remain 0 after first tick");
        game.tick();
        assertTrue(game.getScore() == 1, "Score should be 1 after pipe's trailing edge crosses bird");
        assertFalse(game.isGameOver(), "Game should not be over when pipe passes bird");
        assertEquals(51, game.getBirdY(), "Bird's Y-coordinate should be 51 after first tick");
        assertEquals(53, game.getBirdY(), "Bird's Y-coordinate should be 53 after second tick");
    }
}