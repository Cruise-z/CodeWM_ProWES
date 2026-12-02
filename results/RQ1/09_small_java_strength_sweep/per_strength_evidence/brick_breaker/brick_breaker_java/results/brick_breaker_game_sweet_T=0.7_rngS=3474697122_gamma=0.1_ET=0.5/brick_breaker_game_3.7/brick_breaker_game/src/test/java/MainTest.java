import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Execute the main method entry point
        Main.main(new String[0]);
        
        // Verify that the main method completes successfully without exceptions
        // Note: Since main does not return anything and does not throw exceptions in a controlled manner,
        //       we can infer success by the absence of thrown exceptions. This test ensures no exceptions are thrown.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture: fresh Engine; call reset(); clearBricks(); addBrick(5,3,1); setBall(5,4,0,-1).
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        
        // Calls: tick(Main.Move.NONE); getScore(); getLives(); isLevelCleared(); getBrickCount().
        engine.tick(Main.Move.NONE);
        int score = engine.getScore();
        int lives = engine.getLives();
        boolean levelCleared = engine.isLevelCleared();
        int brickCount = engine.getBrickCount();
        
        // Expected: getScore()=100; getLives()=3; isLevelCleared()=true; getBrickCount()=0.
        assertEquals(100, score, "Score should be 100");
        assertEquals(3, lives, "Lives should remain 3");
        assertEquals(true, levelCleared, "Level should be cleared");
        assertEquals(0, brickCount, "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture: fresh Engine; call reset(); clearBricks(); setBall(5,9,0,1).
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        
        // Calls: tick(Main.Move.NONE); getScore(); getLives(); isLevelCleared().
        engine.tick(Main.Move.NONE);
        int score = engine.getScore();
        int lives = engine.getLives();
        boolean levelCleared = engine.isLevelCleared();
        
        // Expected: getLives()=2; getScore()=0; isLevelCleared()=false.
        assertEquals(0, score, "Score should remain 0");
        assertEquals(2, lives, "Lives should be decremented to 2");
        assertEquals(false, levelCleared, "Level should not be cleared");
    }
}