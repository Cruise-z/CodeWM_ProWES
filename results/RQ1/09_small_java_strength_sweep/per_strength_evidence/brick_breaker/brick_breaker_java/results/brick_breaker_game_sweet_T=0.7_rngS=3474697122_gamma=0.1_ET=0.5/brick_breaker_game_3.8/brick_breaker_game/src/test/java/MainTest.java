import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Execute the main method entry point
        Main.main(new String[0]);
        
        // Verify that the main method completes successfully without exceptions
        // Note: Since main does not return anything and does not throw exceptions in a controlled manner in this setup,
        //       we are only confirming that it runs without failing.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Create a new engine and reset it to start a fresh game
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Set up a fixture: one brick at (5,3) with durability 1,
        // and a ball at (5,4) with velocity (0,-1)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Verify the expected results:
        // - Score should be 100 (one brick destroyed)
        // - Lives should remain 3
        // - LevelCleared should be true (level cleared as the last brick was removed)
        // - Brick count should be 0
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "LevelCleared should be true");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Create a new engine and reset it to start a fresh game
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Set up a fixture: no bricks, and a ball at (5,9) with velocity (0,1)
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Verify the expected results:
        // - Lives should be decremented to 2
        // - Score should remain 0
        // - LevelCleared should be false (no bricks were removed)
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2");
        assertEquals(false, engine.isLevelCleared(), "LevelCleared should be false");
    }
}