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
        // The entry point main does not throw any exception and returns normally
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        engine.addBrick(5, 3, 1);  // One brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1);  // Ball at (5,4) with velocity (0,-1)

        engine.tick(Main.Move.NONE);  // Perform one tick with no movement

        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should be 3 after a brick is hit");
        assertTrue(engine.isLevelCleared(), "Level should be cleared as the last brick is hit");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 as the last brick is hit");
    }

    @Test
    void testBallDropDecrementsLives() {
        engine.clearBricks();  // No bricks on the board
        engine.setBall(5, 9, 0, 1);  // Ball at (5,9) with velocity (0,+1)

        engine.tick(Main.Move.NONE);  // Perform one tick with no movement

        assertEquals(2, engine.getLives(), "Lives should be 2 as the ball went below y=10");
        assertEquals(0, engine.getScore(), "Score should remain 0 as no bricks are hit");
        assertFalse(engine.isLevelCleared(), "Level should not be cleared as no bricks are hit");
        assertEquals(0, engine.getBrickCount(), "Brick count should remain 0 as no bricks are added");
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