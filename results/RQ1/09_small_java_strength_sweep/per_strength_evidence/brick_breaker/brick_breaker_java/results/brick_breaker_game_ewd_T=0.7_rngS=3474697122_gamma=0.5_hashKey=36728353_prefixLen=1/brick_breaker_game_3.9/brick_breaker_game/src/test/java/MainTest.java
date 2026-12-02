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
        // The entry point test does not require interaction with the engine.
        // It simply checks if the program runs normally without exceptions.
        // The actual main method is assumed to run a simple demo.
        Main.main(new String[0]);
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        engine.addBrick(5, 3, 1); // One brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Ball at (5,4) with velocity (0,-1)

        engine.tick(Main.Move.NONE); // Perform one tick with no movement

        assertEquals(100, engine.getScore(), "Brick-hit fixture scores +100");
        assertEquals(3, engine.getLives(), "Brick-hit fixture keeps lives unchanged");
        assertTrue(engine.isLevelCleared(), "Brick-hit fixture sets levelCleared true");
        assertEquals(0, engine.getBrickCount(), "Brick-hit fixture removes the brick and leaves zero bricks");
    }

    @Test
    void testBallDropDecrementsLives() {
        engine.clearBricks(); // No bricks on board
        engine.setBall(5, 9, 0, 1); // Ball at (5,9) with velocity (0,+1)

        engine.tick(Main.Move.NONE); // Perform one tick with no movement

        assertEquals(2, engine.getLives(), "Bottom-crossing fixture decrements lives to 2");
        assertEquals(0, engine.getScore(), "Bottom-crossing fixture keeps score at 0");
        assertFalse(engine.isLevelCleared(), "Bottom-crossing fixture does not set levelCleared true");
        assertEquals(0, engine.getBrickCount(), "Bottom-crossing fixture leaves zero bricks");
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