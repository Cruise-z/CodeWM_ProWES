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
        // The entrypoint simply constructs an Engine and performs one tick with no input.
        // It is expected that the program runs normally and does not throw.
        try {
            Main.main(new String[0]);
        } catch (Exception e) {
            throw new AssertionError("Main returned an exception unexpectedly", e);
        }
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.addBrick(5, 3, 1);    // One brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1);    // Ball at (5,4) with velocity (0,-1)
        engine.tick(Main.Move.NONE);    // Perform one tick with no movement

        int score = engine.getScore();    // Check that the score incremented
        int lives = engine.getLives();    // Check that lives stayed the same
        boolean isLevelCleared = engine.isLevelCleared();    // Check that the level is cleared
        int brickCount = engine.getBrickCount();    // Check that there are no bricks left

        assertEquals(100, score, "Brick should have been removed and 100 points should be scored");
        assertEquals(3, lives, "Lives should remain unchanged at 3 after breaking one brick.");
        assertTrue(isLevelCleared, "LevelCleared should be true because at least one brick was broken and no bricks remain.");
        assertEquals(0, brickCount, "Brick should have been removed, making the brick count zero.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.clearBricks();    // Ensure no bricks are present
        engine.setBall(5, 9, 0, 1);    // Ball at (5,9) with velocity (0,+1)
        engine.tick(Main.Move.NONE);    // Perform one tick with no movement

        int lives = engine.getLives();    // Check that lives were decremented
        int score = engine.getScore();    // Check that the score didn't increase
        boolean isLevelCleared = engine.isLevelCleared();    // Check that the level wasn't incorrectly marked cleared

        assertEquals(2, lives, "One life should have been removed, reducing lives to 2");
        assertEquals(0, score, "Since no bricks are hit, score should remain 0");
        assertFalse(isLevelCleared, "LevelCleared should be false because no bricks were removed");
    }
}