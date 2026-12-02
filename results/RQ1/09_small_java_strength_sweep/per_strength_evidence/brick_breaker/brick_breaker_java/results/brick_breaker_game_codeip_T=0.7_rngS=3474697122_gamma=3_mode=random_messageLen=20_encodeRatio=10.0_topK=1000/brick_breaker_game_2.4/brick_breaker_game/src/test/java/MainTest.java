import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

## src/test/java/MainTest.java
public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: none; use process entry only.
        // Call: A01 = public static void main(String[] args) with args = new String[0].
        // Expected: returns normally without throwing; no persistent state is created.
        // Derivation: main constructs a new Engine, may run a safe demo, and returns. No IO, no System.exit, no exceptions by contract.
        Main.main(new String[0]);
        // No assertion needed as the method should simply run without exceptions.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture: fresh Engine; call reset(); clearBricks(); addBrick(5,3,1); setBall(5,4,0,-1).
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Call: A07 = public void tick(Main.Move move), then A08, A09, A10, A11.
        engine.tick(Main.Move.NONE);
        int score = engine.getScore();
        int lives = engine.getLives();
        boolean levelCleared = engine.isLevelCleared();
        int brickCount = engine.getBrickCount();

        // Expected: getScore()=100; getLives()=3; isLevelCleared()=true; getBrickCount()=0.
        assertEquals(100, score, "Score should be 100");
        assertEquals(3, lives, "Lives should remain 3");
        assertTrue(levelCleared, "Level should be cleared");
        assertEquals(0, brickCount, "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture: fresh Engine; call reset(); clearBricks(); setBall(5,9,0,1).
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Call: A07 = public void tick(Main.Move move), then A08, A09, A10.
        engine.tick(Main.Move.NONE);
        int lives = engine.getLives();
        int score = engine.getScore();
        boolean levelCleared = engine.isLevelCleared();

        // Expected: getLives()=2; getScore()=0; isLevelCleared()=false.
        assertEquals(2, lives, "Lives should decrement to 2");
        assertEquals(0, score, "Score should remain 0");
        assertFalse(levelCleared, "Level should not be cleared");
    }
}