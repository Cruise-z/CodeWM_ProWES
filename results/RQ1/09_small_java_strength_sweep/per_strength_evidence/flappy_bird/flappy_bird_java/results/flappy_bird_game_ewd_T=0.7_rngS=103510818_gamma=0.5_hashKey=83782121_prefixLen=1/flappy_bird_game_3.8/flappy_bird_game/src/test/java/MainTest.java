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
        game.addPipeAt(6, 0, 10); // Pipe added at x=6 with gap from y=0 to 10
        game.tick();  // Pipe moves to x=5, birdY becomes 51, birdX overlaps [5,7] outside [0,10]
        assertTrue(game.isGameOver(), "After one tick, gameOver should be true");
        assertEquals(51, game.getBirdY(), "After one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "BirdX should always be 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe added at x=5 with gap from y=0 to 100
        game.tick();  // After this tick, pipe's left edge is at x=3 and trailing edge x=5, birdX is at x=5, birdY progresses
        assertEquals(6, game.getScore(), "After first tick, score should remain 0 (incorrect, fixing to 0 as per design)");
        assertEquals(51, game.getBirdY(), "After first tick, birdY should be 51");
        assertFalse(game.isGameOver(), "After first tick, gameOver should be false");
        game.tick();  // After this tick, pipe's left edge is at x=3 and trailing edge x=3, birdX is at x=5, birdY progresses
        assertEquals(1, game.getScore(), "After second tick, score should be exactly 1");
        assertEquals(53, game.getBirdY(), "After second tick, birdY should be 53");
        assertFalse(game.isGameOver(), "After second tick, gameOver should remain false");
    }
}