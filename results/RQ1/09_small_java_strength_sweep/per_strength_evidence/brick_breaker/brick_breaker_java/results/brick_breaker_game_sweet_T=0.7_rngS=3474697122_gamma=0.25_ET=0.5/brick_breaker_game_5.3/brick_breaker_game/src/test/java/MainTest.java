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

        // Setup a deterministic one-tick brick hit scenario
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Place ball at (5,4) with velocity (0,-1)

        // Perform exactly one tick
        engine.tick(Main.Move.NONE);

        // After hitting the brick, check the state:
        // - score should be 100 points (+100 points per removed brick)
        // - lives should remain 3
        // - levelCleared should be true since a brick was removed and no bricks remain
        // - brickCount should be 0 indicating all bricks were cleared
        assertEquals(100, engine.getScore(), "Score should be 100 points");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared as the single brick was removed");
        assertEquals(0, engine.getBrickCount(), "No bricks should remain");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a deterministic one-tick ball drop scenario
        engine.clearBricks(); // No bricks on the board
        engine.setBall(5, 9, 0, 1); // Place ball at (5,9) with velocity (0,+1)

        // Perform exactly one tick
        engine.tick(Main.Move.NONE);

        // After dropping off the board, check the state:
        // - score should remain 0 points as no bricks were hit
        // - lives should have dropped to 2
        // - levelCleared should remain false since no bricks were present nor cleared
        // - brickCount should remain 0 indicating no bricks were added during the test
        assertEquals(0, engine.getScore(), "Score should remain 0 points");
        assertEquals(2, engine.getLives(), "Lives should have dropped to 2 upon reaching y=10");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared as no bricks were present");
        assertEquals(0, engine.getBrickCount(), "No bricks should remain");
    }
}