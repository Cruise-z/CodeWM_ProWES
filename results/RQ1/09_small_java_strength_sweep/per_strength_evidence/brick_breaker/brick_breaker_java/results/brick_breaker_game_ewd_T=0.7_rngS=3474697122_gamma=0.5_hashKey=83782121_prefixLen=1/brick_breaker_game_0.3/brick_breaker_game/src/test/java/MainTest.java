import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Test method: testMainEntrypoint
        // API declarations: A01 = public static void main(String[] args)
        // Expected: Main returns normally without an exception.
        
        // Since Main.main() is expected to return normally without exceptions,
        // we simply call it and expect no exceptions to be thrown.
        Main.main(new String[0]);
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

        // Expected: One brick at (5,3) with durability 1; ball at (5,4) with velocity (0,-1); after tick(NONE): score=100, lives=3, levelCleared=true, brickCount=0.

        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should be 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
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

        // Expected: With no bricks, ball at (5,9) velocity (0,+1); after tick(NONE): lives=2, score=0, levelCleared=false.

        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(0, engine.getScore(), "Score should be 0");
        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
    }
}