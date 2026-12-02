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
        // Setup fixture: one brick at (5,3), ball at (5,4) with velocity (0,-1), one tick to collide with brick and remove it
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        
        engine.tick(Main.Move.NONE);

        // Assertions to verify the brick is hit, score updated, and level cleared
        assertEquals(100, engine.getScore(), "Incorrect score after brick hit");
        assertEquals(3, engine.getLives(), "Incorrect lives after brick hit");
        assertTrue(engine.isLevelCleared(), "Level is not cleared after removing the last brick");
        assertEquals(0, engine.getBrickCount(), "Incorrect brick count after removing the last brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup fixture: no bricks, ball at (5,9) with velocity (0,+1), one tick to drop below board height 10
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        
        engine.tick(Main.Move.NONE);

        // Assertions to verify lives are decremented but score and level are unchanged
        assertEquals(2, engine.getLives(), "Incorrect lives after ball dropout");
        assertEquals(0, engine.getScore(), "Incorrect score after ball dropout");
        assertFalse(engine.isLevelCleared(), "Level is cleared after bottom boundary crossing without removing any bricks");
        assertEquals(0, engine.getBrickCount(), "Incorrect brick count after bottom boundary crossing without bricks present");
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