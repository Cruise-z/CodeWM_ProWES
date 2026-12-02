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
        assertEquals(-4, game.getVy(), "After a tick, vy should increase by 1");
        assertEquals(46, game.getBirdY(), "After a tick, birdY should increase by initial vy and then decrease by 1 due to gravity");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        assertEquals(1, game.getPipeCount(), "One pipe should have been added");
        game.tick();
        assertTrue(game.isGameOver(), "Bird should overlap with pipe and be game over");
        assertEquals(51, game.getBirdY(), "Bird Y should be incremented by initial velocity and then affected by gravity");
        assertEquals(5, game.getBirdX(), "Bird X should remain constant at 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        assertEquals(1, game.getPipeCount(), "One pipe should have been added");
        game.tick();
        assertEquals(6, game.pipes.get(0).x, "After a tick, pipe's X should have decreased by 1");
        assertEquals(0, game.getScore(), "No scoring yet, pipe trailing edge has not crossed the birdX");
        assertFalse(game.isGameOver(), "No collision, bird inside the pipe gap");

        game.tick();
        assertEquals(5, game.pipes.get(0).x, "After another tick, pipe's X should have decreased by another 1");
        assertEquals(1, game.getScore(), "After a tick, pipe trailing edge should have passed the birdX, incrementing score");
        assertFalse(game.isGameOver(), "No collision, bird inside the pipe gap");

        assertEquals(51, game.getBirdY(), "Bird Y should progress from initial position");
        assertEquals(5, game.getBirdX(), "Bird X should remain constant at 5");
    }
}