import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main runs without exceptions and completes successfully.
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup: Create the main engine and place bricks and ball
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Place ball at (5,4) with velocity (0,-1)

        // Execute: Perform one tick with no move
        engine.tick(Main.Move.NONE);

        // Verify: After hitting the brick, check the state
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after removing the single brick");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left after removing the single brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: Create the main engine and place bricks and ball
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place ball at (5,9) with velocity (0,+1)

        // Execute: Perform one tick with no move
        engine.tick(Main.Move.NONE);

        // Verify: After dropping the ball, check the state
        assertEquals(0, engine.getScore(), "Score should remain 0 after missing the brick");
        assertEquals(2, engine.getLives(), "Lives should drop to 2 after missing the brick");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared as the ball was missed");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left (no bricks were added)");
    }
}