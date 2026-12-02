import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    private Main.Engine engine;

    @BeforeEach
    public void setUp() {
        engine = new Main.Engine();
        engine.reset();
    }

    @Test
    public void testMainEntrypoint() {
        // The entrypoint simply constructs an Engine and may run a safe demo, and returns.
        new Main();
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should be 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertEquals(0, engine.getScore(), "Score should be 0");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
    }
}