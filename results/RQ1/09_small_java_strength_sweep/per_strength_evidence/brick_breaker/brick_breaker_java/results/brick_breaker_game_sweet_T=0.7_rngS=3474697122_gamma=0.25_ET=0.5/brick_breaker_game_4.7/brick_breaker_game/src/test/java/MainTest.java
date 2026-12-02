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

        // Setup a brick at (5,3) with durability 1
        engine.addBrick(5, 3, 1);

        // Place the ball at (5,4) with velocity (0,-1)
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no move
        engine.tick(Main.Move.NONE);

        // After hitting the brick, we expect:
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "No bricks should remain");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear all bricks
        engine.clearBricks();

        // Place the ball at (5,9) with velocity (0,1)
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no move
        engine.tick(Main.Move.NONE);

        // After dropping off the bottom, we expect:
        assertEquals(2, engine.getLives(), "Lives should decrement to 2");
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
    }
}