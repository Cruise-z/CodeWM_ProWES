import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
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
        game.flap();
        assertEquals(-5, game.getVy(), "Flap should set vy to -5");
        game.tick();
        assertEquals(-4, game.getVy(), "After a tick, vy should increase by 1 to -4");
        assertEquals(46, game.getBirdY(), "After a tick, birdY should increase by vy to 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        assertEquals(1, game.getPipeCount(), "One pipe should be added");
        game.tick();
        assertTrue(game.isGameOver(), "Bird collides with the pipe, so gameOver should be true");
        assertEquals(51, game.getBirdY(), "After a tick, birdY becomes 51");
        assertEquals(5, game.getBirdX(), "BirdX remains 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        assertEquals(1, game.getPipeCount(), "One pipe should be added");
        game.tick();
        assertEquals(6, game.pipes.get(0).x, "After a tick, pipe's x should be 6");
        assertEquals(0, game.getScore(), "Score should remain 0 after one tick");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(51, game.getBirdY(), "After a tick, birdY becomes 51");
        game.tick();
        assertEquals(5, game.pipes.get(0).x, "After a tick, pipe's x should be 5");
        assertEquals(1, game.getScore(), "Score should increase to 1 after trailing edge crosses birdX");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(53, game.getBirdY(), "After a tick, birdY becomes 53");
    }
}