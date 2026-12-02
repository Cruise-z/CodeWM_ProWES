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
        // The entrypoint simply constructs an Engine and resets it, returning normally without an exception.
        new Main();
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup: Add a brick and position the ball to hit it.
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Action: Perform one tick with no movement.
        engine.tick(Main.Move.NONE);

        // Assertion: Verify the brick is hit, score updated, and level is cleared.
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertTrue(engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: Clear bricks and position the ball to drop off the bottom.
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Action: Perform one tick with no movement.
        engine.tick(Main.Move.NONE);

        // Assertion: Verify the ball hits the bottom, lives are decremented, and level is not cleared.
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertFalse(engine.isLevelCleared(), "Level should not be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should remain 0");
    }

    private boolean isLevelCleared() {
        return engine.isLevelCleared();
    }

    private void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private void assertFalse(boolean condition, String message) {
        if (condition) {
            throw new AssertionError(message);
        }
    }
}