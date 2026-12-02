import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Execute the main method entry point
        Main.main(new String[0]);
        
        // Verify that the main method completes successfully without exceptions
        // Note: Since main does not return anything and does not throw exceptions in a controlled manner in this setup,
        //       we are only confirming no exceptions are thrown. Actual behavior in production would involve more sophisticated checks.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup: one brick at (5,3) with durability 1; ball at (5,4) with velocity (0,-1)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Execute one tick with no movement
        engine.tick(Main.Move.NONE);

        // Verify:
        // - Score should be 100 (one brick destroyed)
        assertEquals(100, engine.getScore(), "Score should be 100");

        // - Lives should remain 3 (no loss)
        assertEquals(3, engine.getLives(), "Lives should remain 3");

        // - LevelCleared should be true (one brick destroyed and zero bricks left)
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");

        // - Brick count should be 0 (one brick destroyed)
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup: no bricks; ball at (5,9) with velocity (0,+1)
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Execute one tick with no movement
        engine.tick(Main.Move.NONE);

        // Verify:
        // - Lives should be 2 (one life lost)
        assertEquals(2, engine.getLives(), "Lives should be 2");

        // - Score should remain 0 (no brick destroyed)
        assertEquals(0, engine.getScore(), "Score should remain 0");

        // - LevelCleared should be false (no bricks destroyed)
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");

        // - Brick count should remain 0 (no bricks added)
        assertEquals(0, engine.getBrickCount(), "Brick count should remain 0");
    }
}