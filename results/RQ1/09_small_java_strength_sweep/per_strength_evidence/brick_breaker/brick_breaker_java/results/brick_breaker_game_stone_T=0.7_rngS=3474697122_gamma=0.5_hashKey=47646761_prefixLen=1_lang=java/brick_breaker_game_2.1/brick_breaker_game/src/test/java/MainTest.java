import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: none; use process entry only.
        // Calls: A01 = public static void main(String[] args) with args = new String[0].
        Main.main(new String[0]);
        // Expected: Main returns normally without throwing; no persistent state is created.
        // Derivation: main constructs a new Engine, may run a safe demo, and returns. No IO, no System.exit, no exceptions by contract.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture: fresh Engine; call reset(); clearBricks(); addBrick(5,3,1); setBall(5,4,0,-1).
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        // Calls: A02, A03, A05, A06(5,3,1), A04(5,4,0,-1), A07(Main.Move.NONE), then A08, A09, A10, A11.
        engine.tick(Main.Move.NONE);
        int score = engine.getScore();
        int lives = engine.getLives();
        boolean levelCleared = engine.isLevelCleared();
        int brickCount = engine.getBrickCount();
        // Expected: getScore()=100; getLives()=3; isLevelCleared()=true; getBrickCount()=0.
        assertEquals(100, score, "Score should be 100 after hitting the brick.");
        assertEquals(3, lives, "Lives should remain 3 after hitting the brick.");
        assertEquals(true, levelCleared, "Level should be cleared after hitting the last brick.");
        assertEquals(0, brickCount, "Brick count should be 0 after hitting the last brick.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture: fresh Engine; call reset(); clearBricks(); setBall(5,9,0,1).
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        // Calls: A02, A03, A05, A04(5,9,0,1), A07(Main.Move.NONE), then A08, A09, A10.
        engine.tick(Main.Move.NONE);
        int lives = engine.getLives();
        int score = engine.getScore();
        boolean levelCleared = engine.isLevelCleared();
        // Expected: getLives()=2; getScore()=0; isLevelCleared()=false.
        assertEquals(2, lives, "Lives should be decremented to 2 after ball crossing the bottom.");
        assertEquals(0, score, "Score should remain 0 after ball crossing the bottom.");
        assertEquals(false, levelCleared, "Level should not be cleared after ball crossing the bottom without hitting any brick.");
    }
}