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
        // The entrypoint simply constructs an Engine and may run a safe demo.
        // We just check that the setup completes without error.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup fixture: one brick at (5,3) with durability 1; ball at (5,4) with velocity (0,-1)
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Assertions: score should be 100, lives should be 3, levelCleared should be true, brickCount should be 0
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should be 3");
        assertEquals(true, engine.isLevelCleared(), "LevelCleared should be true");
        assertEquals(0, engine.getBrickCount(), "BrickCount should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup fixture: no bricks, ball at (5,9) with velocity (0,+1)
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Assertions: lives should be 2, score should be 0, levelCleared should be false
        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertEquals(0, engine.getScore(), "Score should be 0");
        assertEquals(false, engine.isLevelCleared(), "LevelCleared should be false");
    }
}