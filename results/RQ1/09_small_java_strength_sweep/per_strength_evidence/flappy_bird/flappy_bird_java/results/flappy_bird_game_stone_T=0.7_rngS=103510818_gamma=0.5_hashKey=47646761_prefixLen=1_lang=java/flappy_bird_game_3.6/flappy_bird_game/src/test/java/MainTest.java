import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameState should not be gameOver");
        assertEquals(0, game.getPipeCount(), "Initial pipeCount should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "After one flap and tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After one flap and tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "After one tick with the pipe at (6, 0, 10), gameOver should be true");
        assertEquals(51, game.getBirdY(), "After one tick with the pipe at (6, 0, 10), birdY should be 51");
        assertEquals(5, game.getBirdX(), "After one tick with the pipe at (6, 0, 10), birdX should be 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "After two ticks with the pipe at (5, 0, 100), score should be 1");
        assertFalse(game.isGameOver(), "After two ticks with the pipe at (5, 0, 100), gameOver should be false");
        assertEquals(53, game.getBirdY(), "After two ticks with the pipe at (5, 0, 100), birdY should progress to 53");
    }
}