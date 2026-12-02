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
        // The entrypoint test mainly ensures the program runs normally without crashing.
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup fixture: one brick at (5,3), ball at (5,4) with velocity (0,-1)
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Assertions: score should be 100, lives should be 3, levelCleared should be true, brick count should be 0
        assertEquals(100, engine.getScore(), "Incorrect score after brick hit");
        assertEquals(3, engine.getLives(), "Incorrect number of lives after brick hit");
        assertTrue(engine.isLevelCleared(), "Level should be cleared after last brick is hit");
        assertEquals(0, engine.getBrickCount(), "Brick count should be zero after last brick is hit");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup fixture: no bricks, ball at (5,9) with velocity (0,+1)
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Assertions: ball should have dropped, lives should be 2, score should be 0, levelCleared should be false
        assertEquals(2, engine.getLives(), "Incorrect number of lives after bottom-crossing");
        assertEquals(0, engine.getScore(), "Incorrect score after bottom-crossing");
        assertFalse(engine.isLevelCleared(), "Level should not be cleared after bottom-crossing");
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