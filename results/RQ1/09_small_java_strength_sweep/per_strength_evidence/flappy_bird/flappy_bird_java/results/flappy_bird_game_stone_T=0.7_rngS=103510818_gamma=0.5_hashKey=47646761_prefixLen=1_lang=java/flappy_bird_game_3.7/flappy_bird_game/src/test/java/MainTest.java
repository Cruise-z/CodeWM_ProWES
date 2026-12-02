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
        assertEquals(-4, game.getVy(), "After one flap then one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After one flap then one tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "With pipe at (6, 0, 10) and bird at (5, 51), gameOver should be true");
        assertEquals(51, game.getBirdY(), "After one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "birdX should be 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        assertEquals(0, game.getScore(), "After one tick, score should be 0");
        game.tick();
        assertEquals(1, game.getScore(), "After two ticks, score should be 1");
        assertFalse(game.isGameOver(), "After scoring, gameOver should be false");
        assertEquals(53, game.getBirdY(), "After two ticks, birdY should progress to 53");
    }
}