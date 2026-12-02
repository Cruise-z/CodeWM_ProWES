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
        } catch (Exception e) {
            throw new AssertionError("Main.main should not throw an exception");
        }
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        engine.addBrick(5, 3, 1); // One brick in center
        engine.setBall(5, 4, 0, -1); // Ball positioned above brick moving downward
        engine.tick(Main.Move.NONE); // Collision with brick in next frame

        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick.");
        assertEquals(3, engine.getLives(), "Lives should remain unchanged at 3 after hitting the brick.");
        assertTrue(engine.isLevelCleared(), "Level should be cleared after removing the last brick.");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after removing the brick.");
    }

    @Test
    void testBallDropDecrementsLives() {
        engine.clearBricks(); // No bricks on board
        engine.setBall(5, 9, 0, 1); // Ball positioned at the bottom row, ready to drop
        engine.tick(Main.Move.NONE); // Ball falls off the bottom boundary in next frame

        assertEquals(2, engine.getLives(), "One life should be deducted after the ball hits the bottom.");
        assertEquals(0, engine.getScore(), "Score should remain unchanged at 0.");
        assertFalse(engine.isLevelCleared(), "Level should not be cleared as no bricks were removed.");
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