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
        // Since there's no output or state to check, we implicitly test that no exceptions are thrown.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture setup for brick hit scenario
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Call tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Assertions based on expected outcome of the brick hit scenario
        assertEquals(100, engine.getScore(), "Score after hitting the brick should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting the last brick");
        assertEquals(0, engine.getBrickCount(), "Number of bricks should be 0 after hitting the last brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture setup for bottom-crossing scenario
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Call tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Assertions based on expected outcome of the ball dropping scenario
        assertEquals(0, engine.getScore(), "Score should remain 0 after the ball falls off the screen");
        assertEquals(2, engine.getLives(), "Lives should decrement to 2 after the ball falls off the screen");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared when the ball falls off the screen without hitting any bricks");
    }
}