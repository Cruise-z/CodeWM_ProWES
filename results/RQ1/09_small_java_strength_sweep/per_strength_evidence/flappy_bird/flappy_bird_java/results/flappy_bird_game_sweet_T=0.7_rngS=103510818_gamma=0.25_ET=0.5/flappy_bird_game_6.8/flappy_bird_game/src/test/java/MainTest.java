import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{});
        Main.Game game = new Main.Game();
        assertEquals(5, game.getBirdX(), "Bird X-coordinate should be 5");
        assertEquals(50, game.getBirdY(), "Bird Y-coordinate should be 50");
        assertEquals(0, game.getVy(), "Bird vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Score should be 0");
        assertFalse(game.isGameOver(), "Game should not be over initially");
        assertEquals(0, game.getPipeCount(), "No pipes should be present initially");
    }

    @Test
    public void testFlapPhysics() {
        Main.Game game = new Main.Game();
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "Bird vertical velocity should be -4 after one flap and one tick");
        assertEquals(46, game.getBirdY(), "Bird Y-coordinate should be 46 after one flap and one tick");
    }

    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over as the bird collides with the pipe");
        assertEquals(51, game.getBirdY(), "Bird Y-coordinate should be 51 after colliding with the pipe");
        assertEquals(5, game.getBirdX(), "Bird X-coordinate should remain 5, unchanged");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "Score should be 1 after pipe trailing edge crosses the bird");
        assertFalse(game.isGameOver(), "Game should not be over as the bird does not collide with the pipe");
        assertEquals(53, game.getBirdY(), "Bird Y-coordinate should progress to 53 after two ticks");
    }
}