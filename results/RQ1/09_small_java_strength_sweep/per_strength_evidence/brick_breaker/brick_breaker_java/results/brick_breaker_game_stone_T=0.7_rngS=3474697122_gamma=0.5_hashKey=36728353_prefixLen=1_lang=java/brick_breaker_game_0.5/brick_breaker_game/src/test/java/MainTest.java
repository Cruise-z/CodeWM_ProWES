import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Test method: testMainEntrypoint
        // API declarations: A01 = public static void main(String[] args)
        // Expected: Main returns normally without an exception.

        // Call the main method with no arguments
        Main.main(new String[0]);
        // No assertions needed as the main method is expected to return normally without exceptions
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Test method: testBrickHitScoresAndClearsLevel
        // API declarations: A02 = public Engine()<br/>A03 = public void reset()<br/>A05 = public void clearBricks()<br/>A06 = public void addBrick(int x, int y, int durability)<br/>A04 = public void setBall(int x, int y, int vx, int vy)<br/>A07 = public void tick(Main.Move move)<br/>A08 = public int getScore()<br/>A09 = public int getLives()<br/>A10 = public boolean isLevelCleared()<br/>A11 = public int getBrickCount()
        // Expected: One brick at (5,3) with durability 1; ball at (5,4) with velocity (0,-1); after tick(NONE): score=100, lives=3, levelCleared=true, brickCount=0.

        // Create a new Engine instance and reset it
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear bricks and add a single brick at (5,3) with durability 1
        engine.clearBricks();
        engine.addBrick(5, 3, 1);

        // Set the ball position to (5,4) with velocity (0,-1)
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Assert the expected state
        assertEquals(100, engine.getScore(), "Expected score to be 100");
        assertEquals(3, engine.getLives(), "Expected lives to be 3");
        assertEquals(true, engine.isLevelCleared(), "Expected level to be cleared");
        assertEquals(0, engine.getBrickCount(), "Expected brick count to be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Test method: testBallDropDecrementsLives
        // API declarations: A02 = public Engine()<br/>A03 = public void reset()<br/>A05 = public void clearBricks()<br/>A04 = public void setBall(int x, int y, int vx, int vy)<br/>A07 = public void tick(Main.Move move)<br/>A08 = public int getScore()<br/>A09 = public int getLives()<br/>A10 = public boolean isLevelCleared()
        // Expected: With no bricks, ball at (5,9) velocity (0,+1); after tick(NONE): lives=2, score=0, levelCleared=false.

        // Create a new Engine instance and reset it
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear bricks and set the ball position to (5,9) with velocity (0,+1)
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Assert the expected state
        assertEquals(0, engine.getScore(), "Expected score to be 0");
        assertEquals(2, engine.getLives(), "Expected lives to be 2");
        assertEquals(false, engine.isLevelCleared(), "Expected level not to be cleared");
    }
}