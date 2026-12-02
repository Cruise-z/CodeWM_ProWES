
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
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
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
        assertTrue(game.isGameOver(), "After adding pipe at (6,0,10) and one tick, gameOver should be true");
        assertEquals(51, game.getBirdY(), "After adding pipe at (6,0,10) and one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "BirdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick, pipe trailing edge at 6, birdX at 5, no score yet
        assertEquals(0, game.getScore(), "After adding pipe at (5,0,100) and one tick, score should be 0");
        game.tick(); // Second tick, pipe trailing edge at 5, birdX at 5, score should increment
        assertEquals(1, game.getScore(), "After adding pipe at (5,0,100) and two ticks, score should be 1");
        assertFalse(game.isGameOver(), "After adding pipe at (5,0,100) and two ticks, gameOver should be false");
        assertEquals(53, game.getBirdY(), "After adding pipe at (5,0,100) and two ticks, birdY should progress to 53");
    }
}