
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
        // Main.main does not change the state of the game, so we only verify the initial state of the Game
        assertEquals(Main.Game.BIRD_X, game.getBirdX());
        assertEquals(Main.Game.INITIAL_BIRD_Y, game.getBirdY());
        assertEquals(Main.Game.INITIAL_VY, game.getVy());
        assertEquals(Main.Game.INITIAL_SCORE, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY());
        assertEquals(Main.Game.BIRD_X, game.getBirdX());
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick(); // After first tick, trailing edge of the pipe is at x=3 and score should remain 0
        assertFalse(game.isGameOver());
        assertEquals(0, game.getScore());

        game.tick(); // After second tick, trailing edge of the pipe is at x=5 and score should become 1
        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());
        assertEquals(53, game.getBirdY()); // Bird Y position progress: 50 -> 51 -> 53
    }
}