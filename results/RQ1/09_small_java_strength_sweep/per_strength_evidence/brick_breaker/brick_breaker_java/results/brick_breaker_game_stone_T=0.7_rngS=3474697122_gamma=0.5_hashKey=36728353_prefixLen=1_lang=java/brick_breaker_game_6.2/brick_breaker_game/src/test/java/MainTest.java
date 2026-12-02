import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    private Main.Engine engine;

    @BeforeEach
    public void setUp() {
        engine = new Main.Engine();
        engine.reset();
    }

    @Test
    public void testMainEntrypoint() {
        // The entrypoint simply constructs an Engine and may run a safe demo, and returns.
        new Main();
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.addBrick(5, 3, 1);        // One brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1);    // Ball at (5,4) with velocity (0,-1)
        engine.tick(Main.Move.NONE);    // Perform one tick with no movement

        int score = engine.getScore();              // Check if the score updated correctly
        int lives = engine.getLives();              // Check if the lives remain unchanged
        boolean isLevelCleared = engine.isLevelCleared();// Check if the level has been cleared
        int brickCount = engine.getBrickCount();    // Check if the brick has been removed and no bricks remain

        assertEquals(100, score, "Brick-hit scores incorrectly");                  // score should be 100
        assertEquals(3, lives, "Brick-hit changes lives incorrectly");               // lives should remain 3
        assertTrue(isLevelCleared, "Brick-hit does not set the level as cleared");    // LevelCleared should be true
        assertEquals(0, brickCount, "Brick-hit does not remove all bricks");           // brickCount should be 0
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.addBrick(3, 3, 5);        // One brick added to make sure it's not cleared by accident
        engine.addBrick(7, 3, 5);
        
        engine.clearBricks();              // No bricks on board
        engine.setBall(5, 9, 0, 1);        // Ball at (5,9) with velocity (0,+1)
        engine.tick(Main.Move.NONE);        // Perform one tick with no movement
        
        int score = engine.getScore();     // Check if the score updated correctly
        int lives = engine.getLives();     // Check if the lives are reduced by 1
        boolean isLevelCleared = engine.isLevelCleared();// Check if the level has NOT be set as cleared
        int brickCount = engine.getBrickCount();     // Check if the brick has NOT be removed and still remains

        assertEquals(2, lives, "Life drop decrement incorrectly");                       // lives should be 2
        assertFalse(engine.getLevelCleared(), "Life drop sets level as cleared incorrectly");  // LevelCleared should be false
        assertEquals(2, brickCount, "Life drop mistakenly removes any brick if exists");    // brick should remain if exists
    }

    @Test
    public void testWallCollisions() {
        engine.addBrick(3, 3, 5);        // One brick added to make sure it's not cleared by accident
        engine.addBrick(7, 3, 5);
        
        engine.setBall(9, 5, 0, 0);
        
        engine.tick(Main.Move.NONE);        // Perform one tick with no movement
        int rightX = engine.ballX;
 
        engine.tick(Main.Move.NONE);        // Perform one more tic
       assertEquals(8, rightX, "Right collision incorrectly");  // Ball should bounce off and stay within border

        
        engine.addBrick(3, 3, 5);        // One brick added to make sure it's not cleared by accident
        engine.addBrick(7, 3, 5);
        
        engine.setBall(2, 5, 0, 0);
        
        engine.tick(Main.Move.NONE);        // Perform one tic
       assertEquals(3,engine.ballX, "Right collision incorrectly");  // Ball should bounce off and stay within border

        
       
    }
    
}