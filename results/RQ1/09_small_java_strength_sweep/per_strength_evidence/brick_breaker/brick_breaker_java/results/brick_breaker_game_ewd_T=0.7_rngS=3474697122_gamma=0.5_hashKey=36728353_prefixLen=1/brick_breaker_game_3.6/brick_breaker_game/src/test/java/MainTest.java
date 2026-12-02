import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    private Main.Engine engine;

    @BeforeEach
    void setUp() {
        engine = new Main.Engine();
        engine.reset();
    }

    @Test
    void testMainEntrypoint() {
        // Main.main is expected to return normally without any exceptions.
        // Since Main.main is just a placeholder with no-IO demo, this test asserts that no exception is thrown.
        try {
            Main.main(new String[0]);
            // No exception is thrown
        } catch (Exception e) {
            // If any exception is thrown, test will fail
            throw new AssertionError("Main.main() threw an exception unexpectedly", e);
        }
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        // Setup fixture: one brick at (5,3) with durability 1; ball at (5,4) with velocity (0,-1)
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Assertions: after the tick, score should be 100, lives should be 3, levelCleared should be true, brick count should be 0
        assertEquals(100, engine.getScore(), "Incorrect score after brick hit");
        assertEquals(3, engine.getLives(), "Incorrect lives after brick hit");
        assertTrue(engine.isLevelCleared(), "Level is not cleared after last brick is hit");
        assertEquals(0, engine.getBrickCount(), "Brick should be removed after hit");
    }

    @Test
    void testBallDropDecrementsLives() {
        // Setup fixture: no bricks, ball at (5,9) with velocity (0,+1)
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Assertions: after the tick, lives should be 2, score should be 0, levelCleared should be false
        assertEquals(2, engine.getLives(), "Incorrect lives after bottom-crossing");
        assertEquals(0, engine.getScore(), "Incorrect score after bottom-crossing");
        assertFalse(engine.isLevelCleared(), "Level is cleared after bottom-crossing");
        assertEquals(0, engine.getBrickCount(), "Brick should remain after bottom-crossing");
    }

    private static <T> void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static <T> void assertFalse(boolean condition, String message) {
        if (condition) {
            throw new AssertionError(message);
        }
    }
}