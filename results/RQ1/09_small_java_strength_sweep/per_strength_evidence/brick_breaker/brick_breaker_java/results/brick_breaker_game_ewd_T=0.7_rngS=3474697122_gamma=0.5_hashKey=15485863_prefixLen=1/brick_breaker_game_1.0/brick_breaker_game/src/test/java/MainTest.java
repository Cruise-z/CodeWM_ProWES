import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Test method: testMainEntrypoint
        // API declarations: A01 = public static void main(String[] args)
        // Expected: Main returns normally without an exception.
        
        // Since main does not return anything and should not throw exceptions, we just call it.
        Main.main(new String[0]);
        // No assertions needed as main is expected to return normally without exceptions.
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

        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after removing the last brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after removing the brick");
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

        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(0, engine.getScore(), "Score should remain 0 after ball drop");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball drop");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after ball drop without removing a brick");
    }
}