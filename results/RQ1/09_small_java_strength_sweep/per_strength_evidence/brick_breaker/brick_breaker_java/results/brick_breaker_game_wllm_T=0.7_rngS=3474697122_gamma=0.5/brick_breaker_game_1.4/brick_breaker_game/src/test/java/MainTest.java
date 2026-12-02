import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No assertions needed as main is expected to return normally without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup the brick and ball for a collision
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Perform one tick
        engine.tick(Main.Move.NONE);

        // Assert the expected results
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should be 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup the ball to drop off the bottom
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Perform one tick
        engine.tick(Main.Move.NONE);

        // Assert the expected results
        assertEquals(0, engine.getScore(), "Score should be 0");
        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
    }
}