import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "birdX should initially be 5");
        assertEquals(50, game.getBirdY(), "birdY should initially be 50");
        assertEquals(0, game.getVy(), "vy should initially be 0");
        assertEquals(0, game.getScore(), "score should initially be 0");
        assertFalse(game.isGameOver(), "gameOver should initially be false");
        assertEquals(0, game.getPipeCount(), "pipeCount should initially be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();  // Sets vy to -5
        game.tick();  // Apply gravity (+1 to vy) and bird movement (birdY += vy)

        assertEquals(-4, game.getVy(), "After flap followed by tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After flap followed by tick, birdY should progress from 50 to 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe placed such that it will overlap with the bird after one tick
        game.tick();

        assertTrue(game.isGameOver(), "With addPipeAt(6, 0, 10) then one tick, gameOver should be true");
        assertEquals(51, game.getBirdY(), "birdY should progress from 50 to 51");
        assertEquals(5, game.getBirdX(), "birdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe placed such that it will pass the bird after two ticks
        game.tick();
        assertEquals(6, game.pipes.get(0).x, "After first tick, pipe's left edge should be 6");
        assertEquals(51, game.getBirdY(), "birdY should progress from 50 to 51");

        game.tick();
        assertEquals(5, game.pipes.get(0).x, "After second tick, pipe's left edge should be 5");
        assertEquals(5, game.pipes.get(0).gapStart, "pipe's gapStart should remain 0");
        assertEquals(100, game.pipes.get(0).gapEnd, "pipe's gapEnd should remain 100");

        assertEquals(1, game.getScore(), "After passing through a pipe's tail, score should increase by 1");
        assertFalse(game.isGameOver(), "After passing through a pipe's tail without collision, gameOver should remain false");
        assertEquals(53, game.getBirdY(), "birdY should progress from 51 to 53 after two ticks");

        // Additional ticks to ensure no double-scoring
        game.tick();
        assertEquals(1, game.getScore(), "After passing through a pipe's tail without collision, subsequent ticks should not increase score further");
    }
}