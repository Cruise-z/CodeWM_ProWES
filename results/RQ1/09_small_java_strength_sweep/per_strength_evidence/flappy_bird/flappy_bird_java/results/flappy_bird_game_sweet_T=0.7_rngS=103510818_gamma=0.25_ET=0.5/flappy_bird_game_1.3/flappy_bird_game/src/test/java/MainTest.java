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
        assertEquals(5, game.getBirdX(), "Bird X should be 5");
        assertEquals(50, game.getBirdY(), "Initial bird Y should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Game should not be over initially");
        assertEquals(0, game.getPipeCount(), "Pipe count should be 0 initially");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "Vertical velocity should be -4 after one flap and one tick");
        assertEquals(46, game.getBirdY(), "Bird Y should be 46 after one flap and one tick");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over after colliding with pipe");
        assertEquals(51, game.getBirdY(), "Bird Y should be 51 after colliding with pipe");
        assertEquals(5, game.getBirdX(), "Bird X should remain 5 after colliding with pipe");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "Score should be 1 after pipe's trailing edge crosses the bird");
        assertFalse(game.isGameOver(), "Game should not be over after scoring");
        assertEquals(53, game.getBirdY(), "Bird Y should progress to 53 after two ticks");
    }
}