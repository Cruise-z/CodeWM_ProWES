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
        // The entrypoint simply constructs an Engine and resets it, returning without issues.
        new Main();
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.addBrick(5, 3, 1);    // One brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Ball at (5,4) with velocity (0,-1)
        engine.tick(Main.Move.NONE); 

        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should be 3 after a brick is hit");
        assertTrue(engine.isLevelCleared(), "Level should be cleared as the last brick is hit");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 as the last brick is hit");
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.clearBricks(); // No bricks
        engine.setBall(5, 9, 0, 1); // Ball at (5,9) with velocity (0,+1)
        engine.tick(Main.Move.NONE);

        assertEquals(2, engine.getLives(), "Lives should be 2 as one is lost from the bottom drop");
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertFalse(engine.isLevelCleared(), "LevelCleared should remain false as no bricks are hit");
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion Failed: Expected true");
        }
    }

    private void assertFalse(boolean condition) {
        if (condition) {
            throw new AssertionError("Assertion Failed: Expected false");
        }
    }
}