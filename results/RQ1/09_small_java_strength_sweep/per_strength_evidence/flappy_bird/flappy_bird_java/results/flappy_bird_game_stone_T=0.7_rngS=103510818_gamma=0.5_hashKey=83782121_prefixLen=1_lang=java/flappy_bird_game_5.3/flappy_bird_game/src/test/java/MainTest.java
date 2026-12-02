import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{}); // Call main to ensure no exceptions

        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver state should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap(); // Flap sets immediate vertical velocity
        assertEquals(-5, game.getVy(), "After flap, vy should be -5");

        game.tick();
        assertEquals(-4, game.getVy(), "After first tick, vy should increase by 1 to -4");
        assertEquals(46, game.getBirdY(), "After first tick, birdY should increase by 1*vy to 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe moves to x=5 on next tick
        assertEquals(1, game.getPipeCount(), "After adding a pipe, pipe count should be 1");

        game.tick();
        assertTrue(game.isGameOver(), "After first tick, bird overlaps with pipe's gap and is outside, so gameOver should be true");
        assertEquals(51, game.getBirdY(), "After first tick, birdY becomes 51");
        assertEquals(5, game.getBirdX(), "BirdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe moves to trailing edge x=3 on next two ticks
        assertEquals(1, game.getPipeCount(), "After adding a pipe, pipe count should be 1");

        game.tick();
        assertEquals(51, game.getBirdY(), "After first tick, birdY becomes 51");
        assertEquals(6, game.pipes.get(0).x, "After first tick, pipe's left edge should be x=3");

        game.tick();
        assertEquals(1, game.getScore(), "After second tick, pipe's trailing edge equals birdX, so score should increase to 1");
        assertFalse(game.isGameOver(), "After scoring, gameOver state should remain false");
        assertEquals(53, game.getBirdY(), "After second tick, birdY becomes 53");

        game.tick();
        assertEquals(1, game.getScore(), "Further ticks cannot increase score for the same pipe twice");
    }
}