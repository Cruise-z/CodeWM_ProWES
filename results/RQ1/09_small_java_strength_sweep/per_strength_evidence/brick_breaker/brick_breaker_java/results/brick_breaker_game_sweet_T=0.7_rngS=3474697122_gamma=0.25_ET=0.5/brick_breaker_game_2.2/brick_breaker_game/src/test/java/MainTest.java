import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main completes without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup: Create an engine and set up a brick-hit scenario
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Add a brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Place ball at (5,4) with velocity (0,-1)

        // Execute: Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Verify: After the tick, score should be 100, lives should be 3, level should be cleared, and no bricks should remain
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "No bricks should remain");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: Create an engine and set up a ball-drop scenario
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place ball at (5,9) with velocity (0,+1)

        // Execute: Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Verify: After the tick, lives should be 2, score should remain 0, level should not be cleared, and no bricks should remain
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
        assertEquals(0, engine.getBrickCount(), "No bricks should remain");
    }
}