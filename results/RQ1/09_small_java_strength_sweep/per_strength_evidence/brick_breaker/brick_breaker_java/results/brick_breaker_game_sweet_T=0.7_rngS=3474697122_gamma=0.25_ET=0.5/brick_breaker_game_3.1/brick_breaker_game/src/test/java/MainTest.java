import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main completes successfully without exceptions.
        Main.main(new String[0]);
        // No assertions needed; just ensure main() completes normally without exceptions.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup: Create an engine instance, reset it, clear bricks, add one brick, set ball position and velocity.
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place a brick at (5,3) with durability 1.
        engine.setBall(5, 4, 0, -1); // Place the ball at (5,4) with velocity (0,-1).

        // Execute: Perform one tick with no move.
        engine.tick(Main.Move.NONE);

        // Verify: After the tick, the ball hits the brick, which is destroyed.
        // The score should be 100, lives should remain 3, level should be cleared, and brick count should be 0.
        assertEquals(100, engine.getScore(), "Expected score should be 100");
        assertEquals(3, engine.getLives(), "Expected lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared as the last brick was removed");
        assertEquals(0, engine.getBrickCount(), "Expected brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: Create an engine instance, reset it, clear bricks, and set ball position and velocity.
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place the ball at (5,9) with velocity (0,1).

        // Execute: Perform one tick with no move.
        engine.tick(Main.Move.NONE);

        // Verify: After the tick, the ball falls below the bottom boundary.
        // Lives should be decremented to 2, score should remain 0, and level should not be cleared.
        assertEquals(0, engine.getScore(), "Expected score should remain 0");
        assertEquals(2, engine.getLives(), "Expected lives should be decremented to 2");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared as no brick was removed");
    }
}