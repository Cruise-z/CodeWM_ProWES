import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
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
        assertEquals(-5, game.getVy(), "vy should be -5 after flap");
        game.tick();
        assertEquals(-4, game.getVy(), "vy should be -4 after one tick");
        assertEquals(46, game.getBirdY(), "birdY should be 46 after one tick");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "gameOver should be true after collision");
        assertEquals(51, game.getBirdY(), "birdY should be 51 after collision");
        assertEquals(5, game.getBirdX(), "birdX should be 5 after collision");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        assertEquals(0, game.getScore(), "score should remain 0 after first tick");
        game.tick();
        assertEquals(1, game.getScore(), "score should be 1 after second tick");
        assertFalse(game.isGameOver(), "gameOver should be false after scoring");
        assertEquals(51, game.getBirdY(), "birdY should be 51 after first tick");
        assertEquals(53, game.getBirdY(), "birdY should be 53 after second tick");
    }
}