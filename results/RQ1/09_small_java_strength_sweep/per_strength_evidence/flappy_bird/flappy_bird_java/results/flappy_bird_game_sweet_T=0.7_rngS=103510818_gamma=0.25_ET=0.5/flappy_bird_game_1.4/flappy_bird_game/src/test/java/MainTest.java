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
        assertTrue(game.isGameOver(), "After adding a pipe and one tick, game over should be true due to collision");
        assertEquals(51, game.getBirdY(), "After adding a pipe and one tick, bird Y should be 51");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "After adding a pipe and two ticks, score should be 1");
        assertFalse(game.isGameOver(), "After adding a pipe and two ticks, game over should be false");
        assertEquals(53, game.getBirdY(), "After adding a pipe and two ticks, bird Y should progress from 50 to 51 to 53");
    }
}