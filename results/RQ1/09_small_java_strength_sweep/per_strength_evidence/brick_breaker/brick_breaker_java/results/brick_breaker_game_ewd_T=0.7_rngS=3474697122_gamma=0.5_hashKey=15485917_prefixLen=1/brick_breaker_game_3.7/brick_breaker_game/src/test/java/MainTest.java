import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[]{});  // Expected result: Main returns normally without an exception.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);  // Expected result: levelCleared is true

        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick");
        assertEquals(3, engine.getLives(), "Lives should stay 3 after hitting the brick");
        assertTrue(engine.isLevelCleared(), "LevelCleared should be true after hitting the brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);  // Expected result: lives decreased to 2

        assertEquals(0, engine.getScore(), "Score should stay 0 after dropping the ball");
        assertEquals(2, engine.getLives(), "Lives should be 2 after dropping the ball");
        assertFalse(engine.isLevelCleared(), "LevelCleared should be false after dropping the ball");
    }
}