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
        // Main.main does not return anything and does not open a GUI.
        // This test ensures a Game is constructed properly with the initial state.
        assertEquals(5, game.getBirdX(), "Bird X-coordinate should be 5");
        assertEquals(50, game.getBirdY(), "Initial bird Y-coordinate should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Game should not be over initially");
        assertEquals(0, game.getPipeCount(), "There should be no pipes initially");
    }

    @Test
    public void testFlapPhysics() {
        // Testing one flap followed by one tick.
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "Vy should be -4 after one flap and one tick");
        assertEquals(46, game.getBirdY(), "Bird Y-position should be 46 after one flap and one tick");
    }

    @Test
    public void testCollisionInclusive() {
        // Testing collision scenario where pipe moves, bird overlaps with pipe outside gap.
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over when bird collides with pipe outside gap");
        assertEquals(51, game.getBirdY(), "Bird Y-position should be 51 after pipe move and collision");
        assertEquals(5, game.getBirdX(), "Bird X-position should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // Testing scoring scenario where pipe trailing edge crosses bird.
        game.addPipeAt(5, 0, 100);
        game.tick(); // After first tick, trailing edge at x=6, score should remain 0.
        assertFalse(game.isGameOver(), "Game should not be over when pipe trailing edge does not collide with bird");
        assertEquals(0, game.getScore(), "Score should remain 0 after first tick");
        assertEquals(51, game.getBirdY(), "Bird Y-position should be 51 after first tick");

        game.tick(); // After second tick, trailing edge at x=5, score should be 1.
        assertFalse(game.isGameOver(), "Game should not be over when pipe trailing edge does not collide with bird");
        assertEquals(1, game.getScore(), "Score should be 1 after pipe trailing edge crosses bird");
        assertEquals(53, game.getBirdY(), "Bird Y-position should be 53 after second tick");
    }
}