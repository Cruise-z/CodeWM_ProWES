import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {
    private Main.Engine engine;

    @BeforeEach
    public void setUp() {
        engine = new Main.Engine();
        engine.reset();
    }

    @Test
    public void testMainEntrypoint() {
        // This test simply checks that the main method runs without throwing any exceptions.
        Main.main(new String[]{});
        assertEquals(0, engine.getScore());
        assertEquals(3, engine.getLives());
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertEquals(true, engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(2, engine.getLives());
        assertEquals(0, engine.getScore());
        assertEquals(false, engine.isLevelCleared());
    }

    // Additional test for checking boundary collision at the top
    @Test
    public void testBallTopCollisionRebounds() {
        engine.clearBricks();
        engine.setBall(5, 0, 0, -2); // Moving upwards towards top
        engine.tick(Main.Move.NONE);

        assertEquals(-1, engine.getBallYVelocity(), "Ball should bounce back from the top");
    }

    // Utility methods to get private state of the Engine if needed for more detailed testing
    // These are kept private as per the original design and contract
    // private int getBallX() { return engine.ballX; }
    // private int getBallY() { return engine.ballY; }
    // private int getBallXVelocity() { return engine.ballVX; }
    // private int getBallYVelocity() { return engine.ballVY; }
}