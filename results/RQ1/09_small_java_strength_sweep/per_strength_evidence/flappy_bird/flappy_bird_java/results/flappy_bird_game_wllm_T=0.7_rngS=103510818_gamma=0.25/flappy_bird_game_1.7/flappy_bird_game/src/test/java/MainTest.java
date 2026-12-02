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
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X should be 5");
        assertEquals(Main.Game.INITIAL_BIRD_Y, game.getBirdY(), "Bird Y should be 50");
        assertEquals(Main.Game.INITIAL_VY, game.getVy(), "Vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Score should be 0");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(0, game.getPipeCount(), "No pipes should be present initially");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "Velocity should be -4 after one flap and one tick");
        assertEquals(46, game.getBirdY(), "Bird Y should be 46 after one flap and one tick");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over due to collision");
        assertEquals(51, game.getBirdY(), "Bird Y should be 51 after one tick");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "Score should be 1 after two ticks");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(53, game.getBirdY(), "Bird Y should progress to 53 after two ticks");
    }
}