import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
        game.reset();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "birdX should be 5");
        assertEquals(50, game.getBirdY(), "birdY should be 50");
        assertEquals(0, game.getVy(), "vy should be 0");
        assertEquals(0, game.getScore(), "score should be 0");
        assertFalse(game.isGameOver(), "gameOver should be false");
        assertEquals(0, game.getPipeCount(), "pipeCount should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "vy should be -4 after one flap and one tick");
        assertEquals(46, game.getBirdY(), "birdY should be 46 after one flap and one tick");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "gameOver should be true after adding pipe at (6, 0, 10) and one tick");
        assertEquals(51, game.getBirdY(), "birdY should be 51 after adding pipe at (6, 0, 10) and one tick");
        assertEquals(5, game.getBirdX(), "birdX should be 5 after adding pipe at (6, 0, 10) and one tick");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "score should be 1 after adding pipe at (5, 0, 100) and two ticks");
        assertFalse(game.isGameOver(), "gameOver should be false after adding pipe at (5, 0, 100) and two ticks");
        assertEquals(53, game.getBirdY(), "birdY should progress to 53 after adding pipe at (5, 0, 100) and two ticks");
    }
}