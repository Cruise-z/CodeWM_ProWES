import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    private Main.Engine engine;

    @BeforeEach
    void setUp() {
        engine = new Main.Engine();
        engine.reset(); // Initialize to known good state
    }

    @Test
    void testMainEntrypoint() {
        // Main.main is expected to return normally without exceptions.
        try {
            Main.main(new String[0]);
            // If we get here, it means Main.main executed without issues.
        } catch (Exception e) {
            throw new AssertionError("Main.main should not throw any exceptions", e);
        }
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        engine.addBrick(5, 3, 1); // One brick in center
        engine.setBall(5, 4, 0, -1); // Ball positioned above brick moving downward
        engine.tick(Main.Move.NONE); // Perform one tick with no movement

        assertEquals(100, engine.getScore(), "Incorrect score after brick hit");
        assertEquals(3, engine.getLives(), "Incorrect lives after brick hit");
        assertTrue(engine.isLevelCleared(), "Level is not cleared after removing the last brick");
        assertEquals(0, engine.getBrickCount(), "Brick count is not zero after removing the last brick");
    }

    @Test
    void testBallDropDecrementsLives() {
        engine.clearBricks(); // No bricks on board
        engine.setBall(5, 9, 0, 1); // Ball positioned at the bottom row, moving downward
        engine.tick(Main.Move.NONE); // Perform one tick with no movement

        assertEquals(2, engine.getLives(), "Incorrect lives after bottom-crossing");
        assertEquals(0, engine.getScore(), "Incorrect score after bottom-crossing");
        assertFalse(engine.isLevelCleared(), "Level is cleared incorrectly after bottom-crossing");
        assertFalse(engine.getBrickCount() > 0, "Brick count is not expected");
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