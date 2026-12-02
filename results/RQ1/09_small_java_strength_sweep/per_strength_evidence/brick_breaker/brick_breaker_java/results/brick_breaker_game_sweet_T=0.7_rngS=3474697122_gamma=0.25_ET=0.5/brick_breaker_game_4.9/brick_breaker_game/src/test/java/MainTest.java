import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main completes successfully without exceptions.
        Main.main(new String[0]);
        // No assertions needed; just testing that the entry point method terminates normally.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a brick that the ball will hit.
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place a brick at (5,3) with durability 1.

        // Setup the ball position and velocity so it collides with the brick in the next tick.
        engine.setBall(5, 4, 0, -1); // Place the ball at (5,4) with velocity (0,-1).

        // Perform one tick with no paddle movement.
        engine.tick(Main.Move.NONE);

        // Verify results.
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick.");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick.");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared as the single brick was hit and removed.");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left after removing the single brick.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a clear board with no bricks.
        engine.clearBricks();

        // Setup the ball position and velocity so it drops off the bottom in the next tick.
        engine.setBall(5, 9, 0, 1); // Place the ball at (5,9) with velocity (0,+1).

        // Perform one tick with no paddle movement.
        engine.tick(Main.Move.NONE);

        // Verify results.
        assertEquals(0, engine.getScore(), "Score should remain 0 as no bricks were hit.");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after the ball dropped.");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared as no bricks were present.");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left.");
    }
}