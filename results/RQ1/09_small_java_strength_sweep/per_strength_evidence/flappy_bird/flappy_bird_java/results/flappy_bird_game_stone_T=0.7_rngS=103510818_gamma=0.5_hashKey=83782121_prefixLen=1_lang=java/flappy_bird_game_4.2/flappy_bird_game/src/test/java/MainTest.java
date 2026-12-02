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
        game.tick();
        assertTrue(game.isGameOver(), "After adding a pipe at x=6 with gap [0, 10] and ticking once, gameOver should be true");
        assertEquals(51, game.getBirdY(), "After adding a pipe at x=6 with gap [0, 10] and ticking once, birdY should be 51");
        assertEquals(5, game.getBirdX(), "After adding a pipe at x=6 with gap [0, 10] and ticking once, birdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);  // Pipe moves to x=3, then x=1, then trailing edge equals birdX (5)
        game.tick();
        assertEquals(6, game.pipes.get(0).x, "After first tick, pipe's left edge should be at x=3 and trailing edge should be x=5");
        assertEquals(50, game.getBirdY(), "After first tick, birdY should remain 50");
        assertEquals(0, game.getScore(), "After first tick, score should remain 0");
        assertFalse(game.isGameOver(), "After first tick, gameOver should remain false");

        game.tick();
        assertEquals(5, game.pipes.get(0).x, "After second tick, pipe's left edge should be at x=1 and trailing edge should be x=3");
        assertEquals(51, game.getBirdY(), "After second tick, birdY should progress to 51");
        assertEquals(1, game.getScore(), "After second tick, score should increase to 1");
        assertFalse(game.isGameOver(), "After second tick, gameOver should remain false");

        game.tick();
        assertEquals(3, game.pipes.get(0).x, "After third tick, pipe's left edge should be at x=-1 and trailing edge should be x=1");
        assertEquals(52, game.getBirdY(), "After third tick, birdY should progress to 52");
        assertEquals(1, game.getScore(), "After third tick, score should remain 1");
        assertFalse(game.isGameOver(), "After third tick, gameOver should remain false");
    }
}