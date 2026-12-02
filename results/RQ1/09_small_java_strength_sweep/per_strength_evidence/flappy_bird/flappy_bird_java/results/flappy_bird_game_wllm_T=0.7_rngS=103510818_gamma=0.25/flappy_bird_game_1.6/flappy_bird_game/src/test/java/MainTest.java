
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
        assertEquals(50, game.getBirdY(), "Initial bird Y should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial game over state should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "After one flap and one tick, vertical velocity should be -4");
        assertEquals(46, game.getBirdY(), "After one flap and one tick, bird Y should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game over should be true after collision");
        assertEquals(51, game.getBirdY(), "Bird Y should be 51 after collision");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X should remain 5 after collision");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "Score should be 1 after pipe crosses the bird");
        assertFalse(game.isGameOver(), "Game over should be false after pipe crosses the bird");
        assertEquals(53, game.getBirdY(), "Bird Y should progress to 53 after two ticks");
    }
}