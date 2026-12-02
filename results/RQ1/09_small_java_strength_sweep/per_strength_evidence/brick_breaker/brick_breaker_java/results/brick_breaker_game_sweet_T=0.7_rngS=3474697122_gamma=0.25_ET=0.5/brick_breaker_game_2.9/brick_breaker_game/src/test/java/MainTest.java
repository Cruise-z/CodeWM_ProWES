import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main completes without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup: Create an engine and place a brick that the ball will hit
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place a brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Place the ball at (5,4) moving upwards

        // Execute: Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Verify: After hitting the brick, score should be 100, level cleared, lives unchanged, and no bricks left
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after removing the last brick");
        assertEquals(0, engine.getBrickCount(), "No bricks should remain after clearing the level");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: Create an engine and place the ball at the bottom
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place the ball at (5,9) moving downwards

        // Execute: Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Verify: After dropping below the bottom, lives should be decremented to 2, score should remain 0, and level should not be cleared
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball drops");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball drops");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after ball drops");
    }
}