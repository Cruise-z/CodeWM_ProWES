
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that the main method returns normally without exceptions.
        Main.main(new String[0]);
        // No assertions needed as the main method has no return type and does not produce output.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture: Create a new engine and reset it to its initial state.
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup: Place a single brick at x=5, y=3 with durability 1.
        // Place the ball at x=5, y=4 with velocity (vx=0, vy=-1).
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Action: Perform a tick with no player input.
        engine.tick(Main.Engine.Move.NONE);

        // Assertion: After the tick, the state should reflect:
        // - score should have increased by 100 points (+100 points per removed brick)
        // - lives should remain at the default value (no death in this scenario)
        // - brickCount should drop to 0 (one brick destroyed)
        // - levelCleared should evaluate true since a brick was eliminated, clearing the board
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture: Create a new engine and reset it to its initial state.
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup: Place the ball at x=5, y=9 with velocity (vx=0, vy=1).
        // No bricks should be added so the ball can fall without hitting any.
        engine.setBall(5, 9, 0, 1);

        // Action: Perform a tick with no player input.
        engine.tick(Main.Engine.Move.NONE);

        // Assertion: After the tick, the state should reflect:
        // - score should remain 0 points (no bricks were hit)
        // - lives should decrement to 2
        // - brickCount should remain 0 (no bricks were added)
        // - levelCleared should evaluate false since no bricks were removed
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left");
    }
}