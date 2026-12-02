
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
        // Test that Main.main() runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup: one brick at (5,3), ball at (5,4) with velocity (0,-1)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Execute: one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Verify:
        assertEquals(100, engine.getScore(), "Score after hitting the brick should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared as the last brick was removed");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: no bricks, ball at (5,9) with velocity (0,1)
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Execute: one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Verify:
        assertEquals(0, engine.getScore(), "Score should remain 0 as no brick was hit");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after the ball dropped below the bottom boundary");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared as no brick was removed");
    }
}