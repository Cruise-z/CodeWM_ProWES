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
        // The main method is expected to run without exceptions and return normally.
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup: Add a brick and position the ball to hit the brick
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Action: Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Assertion: Check that the level is cleared, score is updated, and no lives are lost
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: Remove all bricks and position the ball to drop off the bottom
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Action: Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Assertion: Check that lives are decremented, score remains unchanged, and level is not cleared
        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should remain 0");
    }
}