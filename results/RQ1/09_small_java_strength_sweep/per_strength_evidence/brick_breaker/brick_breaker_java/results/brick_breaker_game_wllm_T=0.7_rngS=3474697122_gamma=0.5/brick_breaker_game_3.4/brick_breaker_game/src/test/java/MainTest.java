import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // This test ensures that Main.main() returns normally without any exceptions or IO actions.
        Main.main(new String[0]);
        // No assertions needed as the main method should simply initialize and print state.
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        // Setup: Create an engine instance, reset it, add one brick, set ball position and velocity.
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // One brick at (5, 3) with durability 1.
        engine.setBall(5, 4, 0, -1); // Ball at (5, 4) moving upwards.

        // Act: Perform one tick with no movement.
        engine.tick(Main.Move.NONE);

        // Assert: Check the expected outcomes after the tick.
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick.");
        assertEquals(3, engine.getLives(), "Lives should remain at 3 after hitting the brick.");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting the only brick.");
        assertEquals(0, engine.getBrickCount(), "There should be no bricks left after hitting the only brick.");
    }

    @Test
    void testBallDropDecrementsLives() {
        // Setup: Create an engine instance, reset it, clear bricks, set ball position and velocity.
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Ball at (5, 9) moving downwards.

        // Act: Perform one tick with no movement.
        engine.tick(Main.Move.NONE);

        // Assert: Check the expected outcomes after the tick.
        assertEquals(0, engine.getScore(), "Score should remain at 0 after a life loss.");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after a life loss.");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after a life loss.");
        assertEquals(0, engine.getBrickCount(), "There should be no bricks to begin with.");
    }
}