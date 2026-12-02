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
        assertEquals(1, game.getPipeCount(), "One pipe should be present");
        assertFalse(game.isGameOver(), "No collision initially");

        game.tick();  // After this tick, pipe's left edge is at x=3 and trailing edge at x=5, birdX is still at x=5, not scored yet
        assertEquals(6, game.getPipeCount().intValue(), "One pipe present");
        assertEquals(51, game.getBirdY(), "After first tick, birdY should progress from 50 to 51");
        assertEquals(5, game.getScore(), "After first tick, score should remain 0 as pipe's tail has not crossed yet");

        game.tick();  // After this tick, pipe's left edge is at x=1 and trailing edge at x=3
        assertEquals(1, game.getPipeCount().intValue(), "One pipe present");
        assertEquals(52, game.getBirdY(), "After second tick, birdY should progress from 51 to 52");
        assertEquals(1, game.getScore(), "After second tick, score should increase to 1 as pipe's tail has crossed");
        assertFalse(game.isGameOver(), "No collision, gameOver should remain false");
    }
}