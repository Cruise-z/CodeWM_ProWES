import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "Bird X should be 5 at initialization");
        assertEquals(50, game.getBirdY(), "Bird Y should be 50 at initialization");
        assertEquals(0, game.getVy(), "Bird vertical velocity Y should be 0 at initialization");
        assertEquals(0, game.getScore(), "Score should be 0 at initialization");
        assertFalse(game.isGameOver(), "Game should not be over at initialization");
        assertEquals(0, game.getPipeCount(), "Pipe count should be 0 at initialization");
    }

    @Test
    public void testFlapPhysics() {
        game.flap(); // Initial vy = -5 due to flap
        game.tick(); // Gravity +1 and Bird moves according to vy

        assertEquals(-4, game.getVy(), "After one flap and one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After one flap and one tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe at x = 6, gap from y = 0 to y = 10
        game.tick();

        assertTrue(game.isGameOver(), "Bird collides with pipe outside safe gap, game over should be true");
        assertEquals(5, game.getBirdX(), "Bird X should be 5, overlapping with pipe");
        assertEquals(51, game.getBirdY(), "Bird Y should be 51 after one tick");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe at x = 5, gap from y = 0 to y = 100
        game.tick(); // Pipe's trailing edge is now 6, birdX = 5, score should be 0
        game.tick(); // Pipe's trailing edge is now 5, birdX = 5, score should be 1 and gameOver = false

        assertEquals(1, game.getScore(), "After two ticks, score should be 1 due to bird passing pipe");
        assertFalse(game.isGameOver(), "Bird Y is within the gap, game over should be false");
    }
}