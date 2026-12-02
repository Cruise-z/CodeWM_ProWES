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
        // Setup: Create a new engine instance, reset, clear bricks, add one brick, set ball position, and call tick with no move.
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place a brick at (5,3) with durability 1.
        engine.setBall(5, 4, 0, -1); // Place the ball at (5,4) with velocity (0,-1).

        // Call the tick method with no move (Move.NONE).
        engine.tick(Main.Move.NONE);

        // Verify:
        // - score should be 100 points because the brick was hit and removed.
        // - lives should remain 3 as no loss of life occurred.
        // - levelCleared should be true since there are no more bricks left after removing the single brick.
        // - brickCount should be 0 indicating all bricks were removed.
        assertEquals(100, engine.getScore(), "Score should be 100 points");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared as the single brick was removed");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: Create a new engine instance, reset, clear bricks, set ball position, and call tick with no move.
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place the ball at (5,9) with velocity (0,1).

        // Call the tick method with no move (Move.NONE).
        engine.tick(Main.Move.NONE);

        // Verify:
        // - score should remain 0 points because no brick was hit.
        // - lives should be 2 points because one life was lost when the ball crossed the bottom boundary.
        // - levelCleared should be false since no brick was removed.
        assertEquals(0, engine.getScore(), "Score should remain 0 points");
        assertEquals(2, engine.getLives(), "Lives should be 2 points");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared as no brick was removed");
    }
}