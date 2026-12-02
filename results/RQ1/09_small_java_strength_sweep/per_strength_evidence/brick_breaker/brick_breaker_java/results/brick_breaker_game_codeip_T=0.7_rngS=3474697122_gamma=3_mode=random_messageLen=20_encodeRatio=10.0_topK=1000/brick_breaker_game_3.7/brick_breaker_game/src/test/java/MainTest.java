import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

## src/test/java/MainTest.java
public class MainTest {

    // Test the main entrypoint for normal execution
    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // Since the main method is expected to return normally without exceptions,
        // this test just ensures that no exception is thrown.
        assertTrue(true, "Main.main should execute without throwing an exception.");
    }

    // Test the brick-hit fixture
    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick.");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick.");
        assertTrue(engine.isLevelCleared(), "Level should be cleared as the last brick was hit.");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the brick.");
    }

    // Test the ball-drop life decrement
    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(0, engine.getScore(), "Score should remain 0 after bottom-crossing life loss.");
        assertEquals(2, engine.getLives(), "Lives should decrement to 2 after bottom-crossing life loss.");
        assertFalse(engine.isLevelCleared(), "Level should not be cleared as no brick was hit.");
    }
}