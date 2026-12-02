
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main completes successfully without exceptions.
        Main.main(new String[0]);
        // No assertions needed; simply check for normal return.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture setup for a tick that results in a brick hit and level cleared.
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear any existing bricks and set up a single brick at (5,3) with durability 1.
        engine.clearBricks();
        engine.addBrick(5, 3, 1);

        // Place the ball at (5,4) with velocity (0,-1) directly above the brick.
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no move (Move.NONE).
        engine.tick(Main.Move.NONE);

        // Verify the expected state:
        // - score should be 100 points because the brick was hit and removed.
        // - lives should remain at the initial value of 3.
        // - levelCleared should be true because no bricks remain after the removal.
        // - brickCount should be 0.
        assertEquals(100, engine.getScore(), "Expected score should be 100");
        assertEquals(3, engine.getLives(), "Expected lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Expected level to be cleared as the last brick was removed");
        assertEquals(0, engine.getBrickCount(), "Expected no bricks to remain");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture setup for a tick that results in a ball dropping below the board.
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear any existing bricks to ensure no collisions occur.
        engine.clearBricks();

        // Place the ball at the edge of the board (y=9) with downward velocity (0,1).
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no move (Move.NONE).
        engine.tick(Main.Move.NONE);

        // Verify the expected state:
        // - score should remain at the initial value of 0.
        // - lives should be decremented by 1 to 2.
        // - levelCleared should remain false because no bricks were hit.
        // - brickCount should remain 0.
        assertEquals(0, engine.getScore(), "Expected score should remain 0");
        assertEquals(2, engine.getLives(), "Expected lives to be decremented to 2");
        assertEquals(false, engine.isLevelCleared(), "Expected level to remain not cleared as no bricks were removed");
        assertEquals(0, engine.getBrickCount(), "Expected no bricks to remain");
    }
}