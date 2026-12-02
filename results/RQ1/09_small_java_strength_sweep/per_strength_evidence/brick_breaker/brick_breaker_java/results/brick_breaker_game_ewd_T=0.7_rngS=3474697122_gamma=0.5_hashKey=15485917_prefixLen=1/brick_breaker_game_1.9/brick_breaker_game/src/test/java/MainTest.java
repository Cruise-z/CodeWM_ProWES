import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Test method: testMainEntrypoint
        // API declarations: A01 = public static void main(String[] args)
        // Expected: Main returns normally without an exception.
        Main.main(new String[0]);
        // No assertion needed as long as main completes without exception
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Test method: testBrickHitScoresAndClearsLevel
        // API declarations: A02 = public Engine()<br/>A03 = public void reset()<br/>A05 = public void clearBricks()<br/>A06 = public void addBrick(int x, int y, int durability)<br/>A04 = public void setBall(int x, int y, int vx, int vy)<br/>A07 = public void tick(Main.Move move)<br/>A08 = public int getScore()<br/>A09 = public int getLives()<br/>A10 = public boolean isLevelCleared()<br/>A11 = public int getBrickCount()
        // Expected: The representative brick-hit fixture produces the declared score and cleared-level state.

        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Expected score to be 100");
        assertEquals(3, engine.getLives(), "Expected lives to be 3");
        assertTrue(engine.isLevelCleared(), "Expected level to be cleared");
        assertEquals(0, engine.getBrickCount(), "Expected brick count to be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Test method: testBallDropDecrementsLives
        // API declarations: A02 = public Engine()<br/>A03 = public void reset()<br/>A05 = public void clearBricks()<br/>A04 = public void setBall(int x, int y, int vx, int vy)<br/>A07 = public void tick(Main.Move move)<br/>A08 = public int getScore()<br/>A09 = public int getLives()<br/>A10 = public boolean isLevelCleared()
        // Expected: The bottom-crossing fixture leaves two lives and does not clear the level.

        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(0, engine.getScore(), "Expected score to be 0");
        assertEquals(2, engine.getLives(), "Expected lives to be 2");
        assertFalse(engine.isLevelCleared(), "Expected level not to be cleared");
    }
}