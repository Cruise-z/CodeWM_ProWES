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
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipeCount should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        assertEquals(-5, game.getVy(), "Flap sets vy to -5");
        game.tick();
        assertEquals(-4, game.getVy(), "After one tick, vy should increase by 1 to -4");
        assertEquals(46, game.getBirdY(), "After one tick, birdY should increase by current vy to 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe moves to 5 on next tick
        assertEquals(1, game.getPipeCount(), "One pipe is added to game");
        game.tick();
        assertTrue(game.isGameOver(), "Bird collides with pipe and gameOver should be true");
        assertEquals(51, game.getBirdY(), "Bird Y should be 51");
        assertEquals(5, game.getBirdX(), "Bird X remains 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe moves to 4 and then 3 on next two ticks
        assertEquals(1, game.getPipeCount(), "One pipe is added to game");
        game.tick();
        assertEquals(6, game.getPipes().get(0).x, "After first tick, pipe X should be 6");
        assertEquals(0, game.getScore(), "After first tick, score should remain 0 as pipe is not yet scored");
        assertFalse(game.isGameOver(), "After first tick, gameOver should remain false");
        assertEquals(51, game.getBirdY(), "After first tick, bird Y should progress from 50 to 51");
        assertEquals(5, game.getBirdX(), "Bird X remains 5");
        game.tick();
        assertEquals(5, game.getPipes().get(0).x, "After second tick, pipe X should be 5");
        assertEquals(1, game.getScore(), "After second tick, bird crosses pipe trailing edge, and score should increase to 1");
        assertFalse(game.isGameOver(), "After second tick, gameOver should remain false");
        assertEquals(53, game.getBirdY(), "After second tick, bird Y should progress from 51 to 53");
        assertEquals(5, game.getBirdX(), "Bird X remains 5");
    }
}