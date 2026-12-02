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
        assertEquals(5, game.getBirdX(), "birdX should be initialized to 5");
        assertEquals(50, game.getBirdY(), "birdY should be initialized to 50");
        assertEquals(0, game.getVy(), "vy should be initialized to 0");
        assertEquals(0, game.getScore(), "score should be initialized to 0");
        assertFalse(game.isGameOver(), "gameOver should be initialized to false");
        assertEquals(0, game.getPipeCount(), "pipeCount should be initialized to 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "After one flap and one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After one flap and one tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "After adding a pipe and one tick, gameOver should be true due to collision");
        assertEquals(51, game.getBirdY(), "After one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "birdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        assertEquals(0, game.getScore(), "After one tick, score should remain 0 since the pipe's trailing edge has not crossed birdX");
        assertFalse(game.isGameOver(), "After one tick, gameOver should be false");
        assertEquals(51, game.getBirdY(), "After one tick, birdY should be 51");

        game.tick();
        assertEquals(1, game.getScore(), "After two ticks, score should be 1 as the pipe's trailing edge has crossed birdX");
        assertFalse(game.isGameOver(), "After two ticks, gameOver should remain false");
        assertEquals(53, game.getBirdY(), "After two ticks, birdY should be 53");
    }
}