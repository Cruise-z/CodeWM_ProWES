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
        // Main does not return anything, so we focus on verifying game construction
        assertEquals(5, game.getBirdX(), "Bird X-coordinate should be 5");
        assertEquals(50, game.getBirdY(), "Bird Y-coordinate should be 50");
        assertEquals(0, game.getVy(), "Bird vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Game should not be over initially");
        assertEquals(0, game.getPipeCount(), "There should be no pipes initially");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "Bird vertical velocity should be -4 after one flap and one tick");
        assertEquals(46, game.getBirdY(), "Bird Y-coordinate should be 46 after one flap and one tick");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over as the bird collides with the pipe");
        assertEquals(51, game.getBirdY(), "Bird Y-coordinate should be 51 after colliding with the pipe");
        assertEquals(5, game.getBirdX(), "Bird X-coordinate should remain 5, unchanged due to collision");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick(); // After this tick, trailing edge will be 6, so score should remain 0
        assertFalse(game.isGameOver(), "Game should not be over as the bird is safely passed through the pipe");
        assertEquals(0, game.getScore(), "Score should remain 0 before crossing the pipe trailing edge fully");

        game.tick(); // After this tick, trailing edge will be 5, so score should progress to 1
        assertFalse(game.isGameOver(), "Game should continue as the bird is safely passed through the pipe");
        assertEquals(1, game.getScore(), "Score should progress to 1 after fully crossing the pipe trailing edge");
        assertEquals(53, game.getBirdY(), "Bird Y-coordinate should progress from 51 to 53");
    }
}