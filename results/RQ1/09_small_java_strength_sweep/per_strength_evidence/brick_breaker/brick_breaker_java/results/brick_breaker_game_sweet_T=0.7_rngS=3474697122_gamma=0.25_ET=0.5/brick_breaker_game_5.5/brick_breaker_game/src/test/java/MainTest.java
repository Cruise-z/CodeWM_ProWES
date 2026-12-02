import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main runs without exceptions and does not produce any IO or side effects.
        Main.main(new String[0]);
        // No assertions needed as the main method has no side effects to check besides normal termination.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a known test state: one brick that can be hit and ball setup to collide with it in one tick
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Place ball at (5,4) moving upwards (-1y direction)

        // Execute a tick: no move (engine.tick(Main.Move.NONE))
        engine.tick(Main.Move.NONE);

        // Verify:
        // - score should go up by 100 points (+100 points)
        // - brick should be removed so count goes from 1 to 0
        // - live count is unchanged
        // - level cleared state is True since no bricks left after hit and remove
        assertEquals(100, engine.getScore(), "Expect the score to equal 100");
        assertEquals(0, engine.getBrickCount(), "Expect the brick count to equal 0");
        assertEquals(3, engine.getLives(), "Expect the number of lives to remain 3");
        assertEquals(true, engine.isLevelCleared(), "Expect level cleared state to be true since no bricks left after hit and remove");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a known test state: no bricks and ball setup to collide bottom in one tick
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place ball at (5,9) moving downwards (+1y direction)

        // Execute a tick: no move (engine.tick(Main.Move.NONE))
        engine.tick(Main.Move.NONE);

        // Verify:
        // - score should stay 0 points (+0 points)
        // - brick count is unchanged
        // - live count goes down by 1 to 2
        // - level cleared state is False as the ball did not break any bricks
        assertEquals(0, engine.getScore(), "Expect the score to equal 0");
        assertEquals(0, engine.getBrickCount(), "Expect the brick count to remain 0");
        assertEquals(2, engine.getLives(), "Expect the number of lives to equal 2 after loss of 1 ball fall from top");
        assertEquals(false, engine.isLevelCleared(), "Expect level cleared state to be false since no bricks were ever added");
    }
}