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
        // The entrypoint test does not require interaction with the engine.
        // It simply checks if the program runs normally without exceptions.
        // The actual main method is assumed to run a simple demo.
        Main.main(new String[0]);
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        engine.addBrick(5, 3, 1); // One brick in center
        engine.setBall(5, 4, 0, -1); // Ball positioned above brick moving downward
        engine.tick(Main.Move.NONE); // Perform one tick with no movement

        assertEquals(100, engine.getScore(), "Incorrect score after brick hit");
        assertEquals(3, engine.getLives(), "Incorrect number of lives after brick hit");
        assertTrue(engine.isLevelCleared(), "Level should be cleared after removing the last brick");
        assertEquals(0, engine.getBrickCount(), "Incorrect brick count after removing the last brick");
    }

    @Test
    void testBallDropDecrementsLives() {
        engine.clearBricks(); // No bricks on board
        engine.setBall(5, 9, 0, 1); // Ball positioned at the bottom row, about to drop
        engine.tick(Main.Move.NONE); // Perform one tick with no movement

        assertEquals(2, engine.getLives(), "Incorrect number of lives after bottom-crossing");
        assertEquals(0, engine.getScore(), "Incorrect score after bottom-crossing");
        assertFalse(engine.isLevelCleared(), "Level should not be cleared after bottom-crossing without destroying any bricks");
        assertEquals(0, engine.getBrickCount(), "Incorrect brick count after bottom-crossing");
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