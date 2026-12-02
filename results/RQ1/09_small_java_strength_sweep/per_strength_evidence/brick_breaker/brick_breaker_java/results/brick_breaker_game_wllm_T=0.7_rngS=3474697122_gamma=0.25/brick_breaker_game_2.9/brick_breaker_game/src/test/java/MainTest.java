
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
        // Setup: Create a new engine instance, reset it, clear bricks, add one brick, set ball position and velocity.
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // One brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Ball at (5,4) with velocity (0,-1)

        // Action: Perform one tick with no move
        engine.tick(Main.Move.NONE);

        // Assertion: After hitting the brick, check the expected state
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "No bricks should remain");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: Create a new engine instance, reset it, clear bricks, set ball position and velocity.
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Ball at (5,9) with velocity (0,+1)

        // Action: Perform one tick with no move
        engine.tick(Main.Move.NONE);

        // Assertion: After dropping the ball, check the expected state
        assertEquals(2, engine.getLives(), "Lives should decrement to 2");
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
    }
}