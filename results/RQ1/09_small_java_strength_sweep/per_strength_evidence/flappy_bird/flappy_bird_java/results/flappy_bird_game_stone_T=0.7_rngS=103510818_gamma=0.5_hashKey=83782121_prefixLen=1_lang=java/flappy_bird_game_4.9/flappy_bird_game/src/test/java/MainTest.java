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
        game.flap();  // Flap sets vy to -5
        assertEquals(-5, game.getVy(), "After flap, vy should be -5");
        game.tick();  // Apply gravity (+1 to vy) and bird movement (birdY += vy)
        assertEquals(-4, game.getVy(), "After one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After one tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);  // Pipe moves to x=5, birdX=5 overlaps [5,7]
        assertEquals(1, game.getPipeCount(), "One pipe added");
        game.tick();
        assertTrue(game.isGameOver(), "After one tick, gameOver should be true");
        assertEquals(51, game.getBirdY(), "After one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "After one tick, birdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);  // Pipe trailing edge will reach birdX=5 after two ticks
        assertEquals(1, game.getPipeCount(), "One pipe added");
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");

        game.tick();
        assertEquals(6, game.pipes.get(0).x, "After first tick, pipe's left edge should be at x=6");
        assertEquals(51, game.getBirdY(), "After first tick, birdY should progress to 51");
        assertEquals(5, game.pipes.get(0).gapStart, "Initial pipe gapStart should remain 0");
        assertEquals(100, game.pipes.get(0).gapEnd, "Initial pipe gapEnd should remain 100");
        assertEquals(0, game.getScore(), "After first tick, score should remain 0 as pipe's trailing edge hasn't reached birdX yet.");

        game.tick();
        assertEquals(5, game.pipes.get(0).x, "After second tick, pipe's left edge should now be x=5");
        assertEquals(5, game.pipes.get(0).gapStart, "Initial pipe gapStart should remain 0 after tick");
        assertEquals(100, game.pipes.get(0).gapEnd, "Initial pipe gapEnd should remain 100 after tick");
        assertEquals(52, game.getBirdY(), "After second tick, birdY should progress to 52");  // Bird falls due to gravity
        assertEquals(1, game.getScore(), "After second tick, birdX has passed the pipe's trailing edge, so the score should increase to 1.");
        assertFalse(game.isGameOver(), "After passing through the pipe, gameOver should remain false.");
        assertTrue(game.pipes.get(0).scored, "After passing through the pipe, it should have marked as scored to prevent double-scoring.");
        assertEquals(1, game.pipes.size(), "After scoring, pipe count should remain 1 as no pipe is yet cleared off the screen.");

        game.tick();
        assertEquals(3, game.pipes.get(0).x, "After third tick, pipe's left edge should now be x=3"); // Pipe keeps moving left
        assertEquals(5, game.pipes.get(0).gapStart, "Initial pipe gapStart should remain 0 after tick");
        assertEquals(100, game.pipes.get(0).gapEnd, "Initial pipe gapEnd should remain 100 after tick");
        assertEquals(53, game.getBirdY(), "After third tick, birdY should progress to 53");  // Bird falls due to continuous gravity
        assertEquals(1, game.pipes.size(), "After third tick, pipe count should remain 1 as no pipe is yet cleared off the screen due to scoring.");
        assertEquals(1, game.getScore(), "After third tick, birdX has not passed the pipe's tail again, so the score should remain 1.");
        assertFalse(game.isGameOver(), "After third tick, birdX has not collide with the pipe again, so gameOver should remain false.");
        assertTrue(game.pipes.get(0).scored, "After third tick, pipe's scored state should remain true to prevent double-scoring.");
        
    }
}