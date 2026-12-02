import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipeCount should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "After flap and one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After flap and one tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "After adding a pipe and one tick, game should be over");
        assertEquals(51, game.getBirdY(), "After adding a pipe and one tick, birdY should be 51");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "After adding a pipe and one tick, birdX should be 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        assertEquals(6, game.getPipes().get(0).getX(), "After one tick, the pipe's left edge should be at 6");
        assertEquals(0, game.getScore(), "After one tick, the score should be 0");
        assertFalse(game.isGameOver(), "After one tick, game should not be over");

        game.tick();
        assertEquals(5, game.getPipes().get(0).getX(), "After two ticks, the pipe's left edge should be at 5");
        assertEquals(1, game.getScore(), "After two ticks, the score should be 1");
        assertFalse(game.isGameOver(), "After two ticks, game should not be over");
    }

    // Since getPipes() is a package-private method used in the test for demonstration purposes,
    // we need to expose it or refactor tests to use public methods. Here, we keep the original design.
}