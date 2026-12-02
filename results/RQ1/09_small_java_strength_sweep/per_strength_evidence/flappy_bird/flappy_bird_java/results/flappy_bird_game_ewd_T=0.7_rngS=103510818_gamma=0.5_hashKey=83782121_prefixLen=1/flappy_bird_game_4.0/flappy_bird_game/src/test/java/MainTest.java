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
        Main.main(new String[0]);  // Call to ensure no exception
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();  // Flap sets vy=-5 immediately
        assertEquals(-5, game.getVy(), "After flap, vy should be -5");
        game.tick();  // Apply gravity (+1 to vy) and bird movement (birdY += vy)
        assertEquals(-4, game.getVy(), "After one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After one tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe added at x=6 with gap from y=0 to 10 (inclusive)
        game.tick();  // Pipe moves to x=5, birdY becomes 51, birdX=5 overlaps [5,7]
        assertTrue(game.isGameOver(), "After one tick, gameOver should be true");
        assertEquals(51, game.getBirdY(), "After one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "BirdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe added at x=5 with gap from y=0 to 100 (inclusive)
        assertEquals(1, game.getPipeCount(), "One pipe should have been added");
        assertFalse(game.isGameOver(), "Initial gameOver should be false");
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");

        game.tick();  // After this tick, pipe's left edge becomes 3 and trailing edge becomes 5, birdX is at 5, so it scores
        assertEquals(1, game.getScore(), "After first tick, score should be 1");
        assertFalse(game.isGameOver(), "After first tick, gameOver should remain false");
        assertEquals(51, game.getBirdY(), "After first tick, birdY should progress to 51");

        game.tick();  // After this tick, birdY becomes 52, pipe's left edge becomes 2 and trailing edge becomes 4
        assertEquals(1, game.getScore(), "After second tick, score should remain 1");
        assertFalse(game.isGameOver(), "After second tick, gameOver should remain false");
        assertEquals(52, game.getBirdY(), "After second tick, birdY should progress to 52");

        game.tick();  // After this tick, birdY becomes 53
        assertEquals(1, game.getScore(), "After third tick, score should remain 1");
        assertFalse(game.isGameOver(), "After third tick, gameOver should remain false");
        assertEquals(53, game.getBirdY(), "After third tick, birdY should progress to 53");

        assertEquals(1, game.getPipeCount(), "Only one pipe should remain unscored");
    }
}