import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Test method: testMainEntrypoint
        // API declarations: A01 = public static void main(String[] args)
        // Expected: Main returns normally without an exception.

        // Call the main method with an empty array
        Main.main(new String[0]);
        // No assertion needed as the method should return normally without exceptions
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Test method: testBrickHitScoresAndClearsLevel
        // API declarations: 
        // A02 = public Engine()
        // A03 = public void reset()
        // A05 = public void clearBricks()
        // A06 = public void addBrick(int x, int y, int durability)
        // A04 = public void setBall(int x, int y, int vx, int vy)
        // A07 = public void tick(Main.Move move)
        // A08 = public int getScore()
        // A09 = public int getLives()
        // A10 = public boolean isLevelCleared()
        // A11 = public int getBrickCount()
        // Expected: The representative brick-hit fixture produces the declared score and cleared-level state.

        // Create a new Engine instance
        Main.Engine engine = new Main.Engine();
        // Reset the engine to start a new game
        engine.reset();
        // Clear any existing bricks
        engine.clearBricks();
        // Add a brick at (5,3) with durability 1
        engine.addBrick(5, 3, 1);
        // Set the ball at (5,4) with velocity (0,-1)
        engine.setBall(5, 4, 0, -1);
        // Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Assert that the score is 100
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick");
        // Assert that the lives are 3
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick");
        // Assert that the level is cleared
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting the brick");
        // Assert that the brick count is 0
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Test method: testBallDropDecrementsLives
        // API declarations:
        // A02 = public Engine()
        // A03 = public void reset()
        // A05 = public void clearBricks()
        // A04 = public void setBall(int x, int y, int vx, int vy)
        // A07 = public void tick(Main.Move move)
        // A08 = public int getScore()
        // A09 = public int getLives()
        // A10 = public boolean isLevelCleared()
        // Expected: The bottom-crossing fixture leaves two lives and does not clear the level.

        // Create a new Engine instance
        Main.Engine engine = new Main.Engine();
        // Reset the engine to start a new game
        engine.reset();
        // Clear any existing bricks
        engine.clearBricks();
        // Set the ball at (5,9) with velocity (0,1)
        engine.setBall(5, 9, 0, 1);
        // Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Assert that the score is 0
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball drop");
        // Assert that the lives are 2
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball drop");
        // Assert that the level is not cleared
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after ball drop");
    }
}