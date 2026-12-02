import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // No-IO Demo for testing purposes
        Main.main(new String[0]);
        // Since Main.main does not return anything or have side effects, we simply ensure it runs without exceptions
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        // Setup
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Adding a single brick and setting ball to collide with the brick
        engine.addBrick(5, 3, 1); // x = 5, y = 3, durability = 1
        engine.setBall(5, 4, 0, -1); // x = 5, y = 4, vx = 0, vy = -1 (moving down)

        // Perform one tick
        engine.tick(Main.Move.NONE);

        // Verification
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain at 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    void testBallDropDecrementsLives() {
        // Setup
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear all bricks and place the ball to drop below the board
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // x = 5, y = 9, vx = 0, vy = 1 (moving down)

        // Perform one tick
        engine.tick(Main.Move.NONE);

        // Verification
        assertEquals(0, engine.getScore(), "Score should remain at 0");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should remain at 0");
    }
}