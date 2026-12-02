import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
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
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "BirdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick: pipe's trailing edge is at x = 6, score should be 0
        assertEquals(0, game.getScore(), "After first tick, score should be 0");
        assertFalse(game.isGameOver(), "After first tick, game should not be over");
        game.tick(); // Second tick: pipe's trailing edge is at x = 5, score should be 1
        assertEquals(1, game.getScore(), "After second tick, score should be 1");
        assertFalse(game.isGameOver(), "After second tick, game should not be over");
        assertEquals(51, game.getBirdY(), "After second tick, birdY should be 51");
    }
}