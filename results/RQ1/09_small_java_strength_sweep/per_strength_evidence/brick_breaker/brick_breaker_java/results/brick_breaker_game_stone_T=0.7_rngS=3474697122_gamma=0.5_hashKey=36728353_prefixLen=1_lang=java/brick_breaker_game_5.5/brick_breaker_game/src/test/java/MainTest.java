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
        // The entrypoint simply constructs an Engine and may run a safe demo, and returns.
        new Main();
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.addBrick(5, 3, 1);        // One brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1);    // Ball at (5,4) with velocity (0,-1)
        engine.tick(Main.Move.NONE);    // Perform one tick with no movement

        assertEquals(100, engine.getScore(), "One brick is hit and removed, score should be 100");
        assertEquals(3, engine.getLives(), "Brick removed, lives unchanged at 3");
        assertTrue(engine.isLevelCleared(), "Level is cleared after removing the last brick in this tick");
        assertEquals(0, engine.getBrickCount(), "Brick removed, brick count is zero");
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.clearBricks();           // No bricks
        engine.setBall(5, 9, 0, 1);    // Ball at (5,9) with velocity (0,+1)
        engine.tick(Main.Move.NONE);    // Perform one tick with no movement

        assertEquals(2, engine.getLives(), "Life is lost, lives are decrement to 2");
        assertEquals(0, engine.getScore(), "No bricks removed, score should remain 0");
        assertFalse(engine.isLevelCleared(), "Level is not cleared, lives are still remaining");
        assertFalse(engine.getBrickCount() > 0, "Brick removed, brick count is zero or less than zero if already empty");
    }

    private void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("Assertion Failed: " + message);
        }
    }

    private void assertFalse(boolean condition, String message) {
        if (condition) {
            throw new AssertionError("Assertion Failed: Not " + message);
        }
    }
}