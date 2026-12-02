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

        // Position the ball to collide with the brick.
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no move.
        engine.tick(Main.Move.NONE);

        // Verify results.
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick.");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick.");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after removing the last brick.");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left after clearing the level.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // No bricks on the board.
        engine.clearBricks();

        // Position the ball at the edge where it will drop off.
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no move.
        engine.tick(Main.Move.NONE);

        // Verify results.
        assertEquals(0, engine.getScore(), "Score should remain 0 after missing the brick.");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after missing the brick.");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared as no brick was hit.");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks on the board.");
    }
}