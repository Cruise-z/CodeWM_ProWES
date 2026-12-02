import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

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
        // This test just ensures that Main.main() can be called and exits normally.
        Main.main(new String[0]);
        // Since there's no output or state change expected, we just need to ensure no exception is thrown.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture setup
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Action
        engine.tick(Main.Move.NONE);

        // Assertions
        assertEquals(100, engine.getScore(), "Score should be incremented by 100 for hitting the brick.");
        assertEquals(3, engine.getLives(), "Lives should remain 3 as the ball hits a brick.");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared as the last brick is removed.");
        assertEquals(0, engine.getBrickCount(), "Brick count should be zero as the last brick is removed.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture setup
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Action
        engine.tick(Main.Move.NONE);

        // Assertions
        assertEquals(0, engine.getScore(), "Score should remain 0 as no brick is hit.");
        assertEquals(2, engine.getLives(), "Lives should be decremented by 1 as the ball falls off the screen.");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared as no brick is removed.");
    }
}