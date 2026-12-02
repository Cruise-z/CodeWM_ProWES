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

        // Setup a known test state: one brick that can be hit and ball setup to collide with it in next tick
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Place ball at (5,4) moving upwards (-1y direction)

        // Execute a tick: no move (engine.tick(Main.Move.NONE))
        engine.tick(Main.Move.NONE);

        // Verify:
        // - score should go up, specifically +100 points because of the destroyed brick
        // - brick should have zero durability and get cleared, so count goes to 0
        // - paddle position shouldn't affect brick destruction, so we do not test it directly
        // - paddle position does affect post-collision ball position, which we do not test directly
        // - paddle position does affect life counter which we do not test directly
        // - a level cleared state (levelCleared should go up when all bricks are destroyed in this tick)
        assertEquals(100, engine.getScore(), "Score should have increased by 100");
        assertEquals(0, engine.getBrickCount(), "There should be no bricks left on the board");
        assertEquals(true, engine.isLevelCleared(), "Level is cleared when all bricks are destroyed");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a known test state: no bricks and ball setup to collide bottom in next tick
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place ball at (5,9) moving downwards (+1y direction)

        // Execute a tick: no move (engine.tick(Main.Move.NONE))
        engine.tick(Main.Move.NONE);

        // Verify:
        // - score should remain untouched, specifically 0 points because no collisions happened except with ground
        // - brick should have zero durability and get cleared, so count goes to 0; but there were no bricks
        // - paddle position shouldn't affect brick destruction, so we do not test it directly
        // - paddle position does affect post-collision ball position, which we do not test directly
        // - paddle position does affect life counter which we do test directly
        // - a level cleared state (levelCleared should remain to false since no bricks were ever destroyed)
        assertEquals(0, engine.getScore(), "Score should remain untouched at 0");
        assertEquals(0, engine.getBrickCount(), "There should have been no bricks on the board");
        assertEquals(false, engine.isLevelCleared(), "Level is not cleared when all bricks were not destroyed");
        assertEquals(2, engine.getLives(), "There should be 2 lives remaining since 1 got deducted because of the ball touching the ground");
    }
}