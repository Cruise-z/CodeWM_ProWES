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
        assertTrue(game.isGameOver(), "After one tick, gameOver should be true");
        assertEquals(51, game.getBirdY(), "After one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "birdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);  // Pipe moves to trailing edge x=3 after two ticks
        assertEquals(5, game.getPipeCount(), "After adding a pipe, pipe count should be 1");
        game.tick();
        assertEquals(6, game.getPipeCount(), "After first tick, pipe count should remain 1");
        assertEquals(6, game.getBirdY(), "After first tick, birdY should be 51");
        assertEquals(5, game.getScore(), "After first tick, score should remain 0");
        assertFalse(game.isGameOver(), "After first tick, gameOver should remain false");
        game.tick();
        assertEquals(5, game.getBirdY(), "After second tick, birdY should be 52");
        assertEquals(1, game.getScore(), "After second tick, score should increase to 1");
        assertFalse(game.isGameOver(), "After second tick, gameOver should remain false");
    }
}