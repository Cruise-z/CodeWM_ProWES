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
        // No IO, no System.exit, no exceptions by contract.
        try {
            Main.main(new String[0]);
        } catch (Exception e) {
            throw new AssertionError("Main.main should not throw any exceptions", e);
        }
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.addBrick(5, 3, 1);        // One brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1);     // Ball at (5,4) with velocity (0,-1)
        engine.tick(Main.Move.NONE);     // Perform one tick with no movement

        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertTrue(engine.isLevelCleared(), "LevelCleared should be true");
        assertEquals(0, engine.getBrickCount(), "BrickCount should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.clearBricks();              // No bricks
        engine.setBall(5, 9, 0, 1);        // Ball at (5,9) with velocity (0,+1)
        engine.tick(Main.Move.NONE);       // Perform one tick with no movement

        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertFalse(engine.isLevelCleared(), "LevelCleared should be false");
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