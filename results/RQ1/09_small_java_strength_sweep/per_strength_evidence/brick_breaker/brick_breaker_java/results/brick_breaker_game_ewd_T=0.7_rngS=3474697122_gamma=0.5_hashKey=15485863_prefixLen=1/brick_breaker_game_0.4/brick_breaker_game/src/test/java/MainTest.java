import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Test method: testMainEntrypoint
        // API declarations: A01 = public static void main(String[] args)
        // Expected: Main returns normally without an exception.
        Main.main(new String[0]);
        // No assertions needed as main is expected to return normally without exceptions
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Test method: testBrickHitScoresAndClearsLevel
        // API declarations: A02 = public Engine()<br/>A03 = public void reset()<br/>A05 = public void clearBricks()<br/>A06 = public void addBrick(int x, int y, int durability)<br/>A04 = public void setBall(int x, int y, int vx, int vy)<br/>A07 = public void tick(Main.Move move)<br/>A08 = public int getScore()<br/>A09 = public int getLives()<br/>A10 = public boolean isLevelCleared()<br/>A11 = public int getBrickCount()
        // Expected: One brick at (5,3) with durability 1; ball at (5,4) with velocity (0,-1); after tick(NONE): score=100, lives=3, levelCleared=true, brickCount=0.
        
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Score should be 100 after hitting a brick");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting a brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after removing the last brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after removing the brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Test method: testBallDropDecrementsLives
        // API declarations: A02 = public Engine()<br/>A03 = public void reset()<br/>A05 = public void clearBricks()<br/>A04 = public void setBall(int x, int y, int vx, int vy)<br/>A07 = public void tick(Main.Move move)<br/>A08 = public int getScore()<br/>A09 = public int getLives()<br/>A10 = public boolean isLevelCleared()
        // Expected: With no bricks, ball at (5,9) velocity (0,+1); after tick(NONE): lives=2, score=0, levelCleared=false.
        
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(0, engine.getScore(), "Score should remain 0 after ball drop");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball drop");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after ball drop without hitting bricks");
    }
}