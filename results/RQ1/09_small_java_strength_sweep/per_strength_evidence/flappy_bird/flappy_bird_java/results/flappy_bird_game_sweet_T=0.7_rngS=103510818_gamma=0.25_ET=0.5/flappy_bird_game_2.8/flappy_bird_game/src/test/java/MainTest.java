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
        // Main.main does not perform any IO or modify the game state directly
        Main.main(new String[]{});
        assertEquals(5, game.getBirdX(), "Bird X coordinate should be 5");
        assertEquals(50, game.getBirdY(), "Bird Y coordinate should be 50");
        assertEquals(0, game.getVy(), "Bird vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Score should be 0");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(0, game.getPipeCount(), "There should be no pipes");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "Bird vertical velocity should be -4 after one flap and one tick");
        assertEquals(46, game.getBirdY(), "Bird Y coordinate should be 46 after one flap and one tick");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over as the bird collides with the pipe");
        assertEquals(51, game.getBirdY(), "Bird Y coordinate should be 51 after one tick");
        assertEquals(5, game.getBirdX(), "Bird X coordinate should be 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick(); // After first tick, pipe trailing edge is at x=6, score should remain 0
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(0, game.getScore(), "Score should be 0 after first tick");
        assertEquals(51, game.getBirdY(), "Bird Y coordinate should be 51 after first tick");

        game.tick(); // After second tick, pipe trailing edge is at x=5, score should become 1
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(1, game.getScore(), "Score should be 1 after second tick");
        assertEquals(53, game.getBirdY(), "Bird Y coordinate should be 53 after second tick");
    }
}