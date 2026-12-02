import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main runs without exceptions and completes successfully.
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup: Create the main engine and place bricks and ball
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Place ball at (5,4) with velocity (0,-1)

        // Execute: Perform single tick movement as defined, which leads to brick destruction
        engine.tick(Main.Move.NONE);

        // Verify: Expected outcomes after destroying single brick should match expected score/lives/level-cleared states
        assertEquals(100, engine.getScore(), "score does not match expected score post hit");
        assertEquals(3, engine.getLives(), "lives should remain unchanged post hit");
        assertEquals(true, engine.isLevelCleared(), "level not cleared although last brick destroyed");
        assertEquals(0, engine.getBrickCount(), "brick count is incorrect after destroying single brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: Create the main engine and place bricks and ball
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place ball at (5,9) with velocity (0,1)
        // Note: no bricks should remain to ensure a failure on drop
        
        // Execute: Perform single tick movement as defined, which leads to bottom crossing
        engine.tick(Main.Move.NONE);

        // Verify: Expected outcomes after failing bottom crossing should match expected score/lives/level-cleared states
        assertEquals(2, engine.getLives(), "lives should have dropped to 2 post ball dropping below the board");      
        assertEquals(0, engine.getScore(), "score does not match expected score post ball fall without hitting the brick");
        assertEquals(false, engine.isLevelCleared(), "level erroneously marked as cleared when ball dropped without breaking a brick");
    }
}