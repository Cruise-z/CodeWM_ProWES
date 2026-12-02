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
        game.tick();  // Pipe moves to x=5, bird's new position (after gravity + movement) is y=51, birdX remains 5
        assertTrue(game.isGameOver(), "Bird overlaps with pipe and outside the gap, gameOver should be true");
        assertEquals(51, game.getBirdY(), "After the tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "BirdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe added at x=5 with gap from y=0 to 100 (inclusive)
        assertEquals(1, game.getPipeCount(), "After adding a pipe, pipe count should be 1");
        assertFalse(game.getPipeAt(0).isScored(), "Initially, pipe's scored should be false");
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");  // birdX is always fixed to 5, birdY starts at 50

        game.tick();  // Pipe moves to x=4 and bird's new position (after gravity + movement) is y=51, birdX remains 5, pipe is not yet scored and bird hasn't passed the pipe's tail
        assertEquals(51, game.getBirdY(), "After first tick, birdY should progress from initial 50 to 51");
        assertFalse(game.getPipeAt(0).isScored(), "After first tick, pipe's scored should remain false since bird hasn't yet passed the pipe's tail");

        assertFalse(game.isGameOver(), "Bird doesn't collide with pipe's gap, gameOver should remain false after first tick");
        assertEquals(0, game.getScore(), "After first tick, score should remain 0 as pipe hasn't yet been passed");

        game.tick();  // Pipe moves to x=3 and bird's new position (after gravity + movement) is y=52, birdX remains 5, pipe is now scored and bird hasn't collided with pipe's gap
        assertEquals(52, game.getBirdY(), "After second tick, birdY should progress from previous 51 to 52");
        assertTrue(game.getPipeAt(0).isScored(), "After second tick, pipe's scored should now be true as pipe's tail has been passed");

        assertFalse(game.isGameOver(), "Bird doesn't collide with pipe's gap, gameOver should remain false after second tick");
        assertEquals(1, game.getScore(), "After passing through a pipe's tail without collision, score should now be incremented to 1");
    }

    // Additional helper method for testing purposes only - NOT PART OF PUBLIC API
    private Main.Game.Pipe getPipeAt(final int index) {
        return (Main.Game.Pipe) ((List<? extends Main.Game.Pipe>) (Object) game.pipes).get(index);
    }
}