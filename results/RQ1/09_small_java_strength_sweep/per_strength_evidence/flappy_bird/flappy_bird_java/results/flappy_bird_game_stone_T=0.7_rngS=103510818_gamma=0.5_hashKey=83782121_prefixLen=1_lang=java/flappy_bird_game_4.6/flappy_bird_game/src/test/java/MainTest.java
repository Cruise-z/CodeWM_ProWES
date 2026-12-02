import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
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
        game.tick();

        assertEquals(-4, game.getVy(), "After flap and one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After flap and one tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();

        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver(), "After adding a pipe and one tick, gameOver should be true");
        assertEquals(51, game.getBirdY(), "After adding a pipe and one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "After adding a pipe and one tick, birdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();

        game.addPipeAt(5, 0, 100);
        game.tick();
        assertEquals(6, game.pipes.get(0).x, "After first tick, pipe's left edge should be at x=6");
        assertEquals(0, game.getScore(), "After first tick, score should remain 0");

        game.tick();
        assertEquals(5, game.pipes.get(0).x, "After second tick, pipe's left edge should be at x=5");
        assertEquals(1, game.getScore(), "After second tick, score should increase to 1");
        assertFalse(game.isGameOver(), "After scoring, gameOver should remain false");
        assertEquals(51, game.getBirdY(), "After scoring, birdY should progress to 51");

        game.tick();
        assertEquals(3, game.pipes.get(0).x, "After third tick, pipe's left edge should be at x=3");
        assertEquals(1, game.getScore(), "After third tick, score should remain 1");
        assertFalse(game.isGameOver(), "After third tick, gameOver should remain false");
        assertEquals(53, game.getBirdY(), "After third tick, birdY should progress to 53");
    }
}