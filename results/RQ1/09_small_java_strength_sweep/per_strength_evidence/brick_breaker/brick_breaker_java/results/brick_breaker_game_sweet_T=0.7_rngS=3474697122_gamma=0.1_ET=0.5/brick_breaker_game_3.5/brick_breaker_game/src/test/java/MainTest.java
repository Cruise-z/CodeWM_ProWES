import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main() returns normally without exceptions.
        Main.main(new String[0]);
        // Since Main.main() prints to stdout, we do not assert anything here directly.
        // The successful execution of the method without exceptions is the expected outcome.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup: one brick at (5,3) with durability 1, ball at (5,4) with velocity (0,-1)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Action: Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Assertions: After the tick, score should be 100, lives should be 3, level should be cleared, and brick count should be 0
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup: no bricks, ball at (5,9) with velocity (0,+1)
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Action: Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Assertions: After the tick, lives should be 2, score should remain 0, and level should not be cleared
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(2, engine.getLives(), "Lives should decrement to 2");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
    }
}