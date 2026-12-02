import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main runs without exceptions and completes successfully.
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup: Create a new engine instance, reset, clear bricks, add one brick, set ball position, and call tick with no move.
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place a brick at (5,3) with durability 1.
        engine.setBall(5, 4, 0, -1); // Place the ball at (5,4) with velocity (0,-1).

        // Call the tick method with no move.
        engine.tick(Main.Move.NONE);

        // Verify that the ball hits the brick, removes it, updates the score, and sets level cleared.
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick.");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick.");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after removing the last brick.");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left after removing the brick.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: Create a new engine instance, reset, clear bricks, set ball position, and call tick with no move.
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place the ball at (5,9) with velocity (0,1).

        // Call the tick method with no move.
        engine.tick(Main.Move.NONE);

        // Verify that the ball falls off the board, loses a life, keeps the score at 0, and does not clear the level.
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball dropping off the board.");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball dropping off the board.");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared when ball drops off the board.");
    }
}