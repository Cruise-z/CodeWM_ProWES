import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No need to check for output or exceptions as the main method is expected to return normally without IO or exceptions.
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup fixture: one brick at (5,3) with durability 1; ball at (5,4) with velocity (0,-1)
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Assertions: after the tick, score should be 100, lives should be 3, levelCleared should be true, and brick count should be 0
        assertEquals(100, engine.getScore(), "Expected score to be 100");
        assertEquals(3, engine.getLives(), "Expected lives to be 3");
        assertEquals(true, engine.isLevelCleared(), "Expected level to be cleared");
        assertEquals(0, engine.getBrickCount(), "Expected brick count to be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup fixture: no bricks, ball at (5,9) with velocity (0,+1)
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Assertions: after the tick, lives should be 2, score should be 0, and levelCleared should be false
        assertEquals(2, engine.getLives(), "Expected lives to be 2");
        assertEquals(0, engine.getScore(), "Expected score to be 0");
        assertEquals(false, engine.isLevelCleared(), "Expected level not to be cleared");
    }
}