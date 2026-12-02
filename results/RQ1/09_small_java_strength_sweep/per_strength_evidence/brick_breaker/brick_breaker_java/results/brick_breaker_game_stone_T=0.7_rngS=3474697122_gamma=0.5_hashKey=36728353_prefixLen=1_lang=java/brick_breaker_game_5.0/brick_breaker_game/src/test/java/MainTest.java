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
        // The entrypoint simply constructs an Engine and performs one safe tick.
        engine.tick(Main.Move.NONE);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.addBrick(5, 3, 1); // One brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Ball at (5,4) with velocity (0,-1)
        engine.tick(Main.Move.NONE); // Perform one tick

        assertEquals(100, engine.getScore(), "Incorrect score after brick hit");
        assertEquals(3, engine.getLives(), "Incorrect number of lives after brick hit");
        assertTrue(engine.isLevelCleared(), "Level is not cleared after removing the last brick");
        assertEquals(0, engine.getBrickCount(), "Brick count is not updated correctly after removing the last brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.clearBricks(); // No bricks
        engine.setBall(5, 9, 0, 1); // Ball at (5,9) with velocity (0,+1)
        engine.tick(Main.Move.NONE); // Perform one tick

        assertEquals(2, engine.getLives(), "Incorrect number of lives after bottom-crossing");
        assertEquals(0, engine.getScore(), "Incorrect score after bottom-crossing");
        assertFalse(engine.isLevelCleared(), "Level is cleared after bottom-crossing but no bricks removed");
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