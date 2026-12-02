import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{}); // Call main to ensure no exceptions occur

        Main.Game game = new Main.Game();

        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        Main.Game game = new Main.Game();

        game.flap();
        assertEquals(-5, game.getVy(), "After flap, vy should be -5");

        game.tick();
        assertEquals(-4, game.getVy(), "After one tick after flap, vy should be -4");
        assertEquals(46, game.getBirdY(), "After one tick after flap, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();

        game.addPipeAt(6, 0, 10);
        assertEquals(1, game.getPipeCount(), "After adding a pipe, pipe count should be 1");

        game.tick();
        assertTrue(game.isGameOver(), "After tick with bird overlapping pipe outside gap, gameOver should be true");
        assertEquals(51, game.getBirdY(), "After tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "BirdX should remain at 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();

        game.addPipeAt(5, 0, 100);
        assertEquals(1, game.getPipeCount(), "After adding a pipe, pipe count should be 1");

        game.tick(); // Pipe's trailing edge should be at 6, score should remain 0
        assertEquals(0, game.getScore(), "After first tick, score should be 0");

        game.tick(); // Pipe's trailing edge should be at 5, score should be 1
        assertEquals(1, game.getScore(), "After second tick, score should be 1");
        assertFalse(game.isGameOver(), "After second tick, gameOver should be false");
        assertEquals(51, game.getBirdY(), "After second tick, birdY should be 51");
        assertEquals(53, game.getBirdY(), "After third tick, birdY should be 53");
    }
}