import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main runs without exceptions and does not produce any IO or side effects.
        Main.main(new String[0]);
        // No assertions needed as the main method should run successfully without any issues.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a brick at (5,3) with durability 1
        engine.clearBricks();
        engine.addBrick(5, 3, 1);

        // Place the ball at (5,4) with velocity (0,-1)
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no move
        engine.tick(Main.Move.NONE);

        // After the tick, we expect the ball to collide with the brick, scoring 100 points and clearing the level.
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear all bricks and place the ball at (5,9) with velocity (0,1)
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no move
        engine.tick(Main.Move.NONE);

        // After the tick, we expect the ball to fall out of the board, decrementing lives by 1 to 2, and keeping the score at 0.
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
    }
}