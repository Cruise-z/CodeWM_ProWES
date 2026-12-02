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
        assertEquals(Main.Game.INITIAL_BIRD_Y, game.getBirdY(), "Initial Bird Y should be 50");
        assertEquals(Main.Game.INITIAL_VY, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Game should not be over initially");
        assertEquals(0, game.getPipeCount(), "No pipes should be added initially");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "After flap and one tick, vertical velocity should be -4");
        assertEquals(46, game.getBirdY(), "After flap and one tick, bird Y should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over due to collision");
        assertEquals(51, game.getBirdY(), "Bird Y should be 51 after collision");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X should remain 5 after collision");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "Score should be 1 after pipe's trailing edge crosses the bird");
        assertFalse(game.isGameOver(), "Game should not be over after scoring");
        assertEquals(53, game.getBirdY(), "Bird Y should progress from 50 to 51 to 53");
    }
}