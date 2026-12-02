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
        // The entrypoint simply constructs an Engine and resets it, returning normally without an exception.
        new Main();
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.addBrick(5, 3, 1); // Add a brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Ball at (5,4) moving vertically upwards
        engine.tick(Main.Move.NONE); // Perform one tick with no paddle movement

        // After the tick, the brick should be hit, removed, and the level cleared
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.clearBricks(); // Ensure no bricks are present
        engine.setBall(5, 9, 0, 1); // Ball at (5,9) moving vertically downwards
        engine.tick(Main.Move.NONE); // Perform one tick with no paddle movement

        // After the tick, the ball should fall off the bottom, and one life should be lost
        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
    }
}