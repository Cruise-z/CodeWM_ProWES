import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Test method: testMainEntrypoint
        // API declarations: A01 = public static void main(String[] args)
        // Expected: Main returns normally without an exception.

        // Call Main.main with empty args array
        Main.main(new String[0]);
        // No exception is thrown, test passes implicitly
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Test method: testBrickHitScoresAndClearsLevel
        // API declarations: A02 = public Engine()<br/>A03 = public void reset()<br/>A05 = public void clearBricks()<br/>A06 = public void addBrick(int x, int y, int durability)<br/>A04 = public void setBall(int x, int y, int vx, int vy)<br/>A07 = public void tick(Main.Move move)<br/>A08 = public int getScore()<br/>A09 = public int getLives()<br/>A10 = public boolean isLevelCleared()<br/>A11 = public int getBrickCount()
        // Expected: The representative brick-hit fixture produces the declared score and cleared-level state.

        // Create a new Engine instance and reset it
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear bricks, add one brick, and set ball position and velocity
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Assert expected results
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting a brick");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting a brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting the last brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the last brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Test method: testBallDropDecrementsLives
        // API declarations: A02 = public Engine()<br/>A03 = public void reset()<br/>A05 = public void clearBricks()<br/>A04 = public void setBall(int x, int y, int vx, int vy)<br/>A07 = public void tick(Main.Move move)<br/>A08 = public int getScore()<br/>A09 = public int getLives()<br/>A10 = public boolean isLevelCleared()
        // Expected: The bottom-crossing fixture leaves two lives and does not clear the level.

        // Create a new Engine instance and reset it
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear bricks and set ball position and velocity
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Assert expected results
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball drops");
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball drops");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after ball drops without hitting bricks");
    }
}