import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main completes successfully without exceptions.
        Main.main(new String[0]);
        // No assertions needed. Just ensure that the main method does not throw
        // an exception when called and exits cleanly.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup: Create the test object and establish initial states using the provided fixtures.
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Fixtures to setup a collision scenario
        engine.clearBricks();
        engine.addBrick(5, 3, 1);   // Place brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Place ball at (5,4) moving down with speed (-1)

        // Execute test: Apply one time-unit (tick) operation.
        engine.tick(Main.Move.NONE);

        // Verify results
        assertEquals(100, engine.getScore(), "Correct score should be 100");
        assertEquals(3, engine.getLives(), "Correct life count should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level must be cleared as the single brick has been destroyed");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left after removing the destroyed ones");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: Create the test object and establish initial states using the provided fixtures.
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Fixtures to setup a falling ball
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);   // Place ball at (5,9) moving down with speed (+1)

        // Execute test: Apply one time-unit (tick) operation.
        engine.tick(Main.Move.NONE);

        // Verify results
        assertEquals(0, engine.getScore(), "Correct score should remain 0");
        assertEquals(2, engine.getLives(), "Correct life count should have dropped to 2 on life-loss trigger");
        assertEquals(false, engine.isLevelCleared(), "Level must not be cleared as the ball crossed bottom border without hitting the brick");
    }
}