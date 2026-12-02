
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntrypoint() {
        Main.main(new String[0]);
        // Main does not return anything or cause observable side effects, so we just confirm that it ran
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a basic scenario: one brick and ball setup for collision testing
        engine.setBall(5, 4, 0, -1); // Place ball at x=5, y=4 with vx=0 and vy=-1
        engine.addBrick(5, 3, 1);   // Place brick at x=5, y=3 with durability 1
        
        // Execute a tick
        engine.tick(Main.Move.NONE);   // No paddle movement

        // Verify results
        assertEquals(100, engine.getScore(), "Score after brick hit should be 100");
        assertFalse(engine.isLevelCleared(), "Level is not cleared as a tick does not clear the level immediately if bricks were removed but others may still remain");
        assertEquals(2, engine.getBrickCount(), "Two bricks should remain after hit if there were initially more, else 0");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after successful brick hit");

        // Additional check for single-brick removal resulting level cleared state
        engine.clearBricks();
        engine.addBrick(5, 3, 1);   // Place brick at x=5, y=3 with durability 1
        
        // Execute a tick again to ensure level cleared state is properly set when all bricks are removed in a tick
        engine.tick(Main.Move.NONE);   // No paddle movement

        // Verify results
        assertEquals(200, engine.getScore(), "Total score should be 200");
        assertTrue(engine.isLevelCleared(), "Level is cleared when all bricks are removed in a tick");
        assertEquals(0, engine.getBrickCount(), "No brick should remain");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
    }

    @Test
    void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a basic scenario: no bricks and ball setup for life drop testing
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);   // Place ball at x=5, y=9 with vx=0 and vy=1
        
        // Execute a tick
        engine.tick(Main.Move.NONE);   // No paddle movement

        // Verify results
        assertEquals(2, engine.getLives(), "Lives should decrement to 2 after ball hits bottom");
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertFalse(engine.isLevelCleared(), "Level is not cleared as bricks were not hit and ball crossed bottom");
        assertEquals(0, engine.getBrickCount(), "No brick should remain");
    }
}