import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // No-IO Demo for testing purposes
        Main.main(new String[0]);
        // Since Main.main does not return any values or states outside of the method, we assert nothing but ensure no exceptions occur.
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        // Setup
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Adding a single brick and setting up the ball to collide with the brick
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // One brick at (5, 3) with durability 1
        engine.setBall(5, 4, 0, -1); // Ball at (5, 4) with velocity (0, -1)

        // Act
        engine.tick(Main.Move.NONE); // Perform one tick

        // Assert
        assertEquals(100, engine.getScore(), "Score after hitting the brick should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain at 3 after hitting the brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared as the only brick is removed in this tick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after removing the only brick");

        // Additional checks for idempotency
        engine.tick(Main.Move.NONE);
        assertEquals(false, engine.isLevelCleared(), "Level should remain cleared but state shouldn't change on subsequent ticks");
    }

    @Test
    void testBallDropDecrementsLives() {
        // Setup
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clearing bricks and setting up the ball to drop below the board
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Ball at (5, 9) with velocity (0, 1)

        // Act
        engine.tick(Main.Move.NONE); // Perform one tick

        // Assert
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after the ball crosses the bottom boundary");
        assertEquals(0, engine.getScore(), "Score should remain at 0");
        assertEquals(false, engine.isLevelCleared(), "Level should remain not cleared as no brick was hit");

        // Additional checks for subsequent ticks after loss
        engine.tick(Main.Move.NONE);
        assertEquals(false, engine.isLevelCleared(), "State should remain consistent with no additional bricks being hit or lost lives decremented further");
    }
}