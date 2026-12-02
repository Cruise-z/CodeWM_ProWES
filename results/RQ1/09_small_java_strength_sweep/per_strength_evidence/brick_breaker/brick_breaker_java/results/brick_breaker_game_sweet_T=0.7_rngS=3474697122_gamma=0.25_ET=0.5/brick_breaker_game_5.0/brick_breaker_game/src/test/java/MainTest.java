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
        engine.addBrick(5, 3, 1);

        // Position the ball to hit the brick.
        engine.setBall(5, 4, 0, -1);

        // Perform one tick.
        engine.tick(Main.Move.NONE);

        // Check the expected results.
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick.");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick.");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after removing the last brick.");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left after removing the hit brick.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup no bricks and place the ball at the edge.
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Perform one tick.
        engine.tick(Main.Move.NONE);

        // Check the expected results.
        assertEquals(0, engine.getScore(), "Score should remain 0 after missing the brick.");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after missing the brick.");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared as no bricks were present.");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left, which is initially set after clearing bricks.");
    }
}