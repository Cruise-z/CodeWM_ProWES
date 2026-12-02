import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No need to assert anything here, just ensure main completes without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup fixture: one brick at (5,3) with durability 1, ball at (5,4) with velocity (0,-1)
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        
        // Perform one tick
        engine.tick(Main.Move.NONE);
        
        // Assertions
        assertEquals(100, engine.getScore(), "Expected score to be 100");
        assertEquals(3, engine.getLives(), "Expected lives to remain 3");
        assertTrue(engine.isLevelCleared(), "Expected level to be cleared");
        assertEquals(0, engine.getBrickCount(), "Expected brick count to be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup fixture: no bricks, ball at (5,9) with velocity (0,+1)
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        
        // Perform one tick
        engine.tick(Main.Move.NONE);
        
        // Assertions
        assertEquals(2, engine.getLives(), "Expected lives to decrement to 2");
        assertEquals(0, engine.getScore(), "Expected score to remain 0");
        assertFalse(engine.isLevelCleared(), "Expected level not to be cleared");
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