import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // Test the main entrypoint behavior
    @Test
    void testMainEntrypoint() {
        // Fixture: none
        // Call main with no arguments
        Main.main(new String[0]);
        
        // Expected: The program should run normally without throwing an exception
        // This is implicit due to lack of IO operations and assertions.
        // Since the main method is only expected to return normally,
        // we assert nothing explicitly here but ensure no exceptions.
        // Expected behavior verified via no exception.
        assertTrue(true, "main should run normally");
    }

    // Test the brick-hit fixture which scores points and potentially clears the level.
    @Test
    void testBrickHitScoresAndClearsLevel() {
        // Fixture
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        // Expected results:
        // getScore() should be 100, lives should remain 3, isLevelCleared() should be true,
        // getBrickCount() should be 0.

        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertTrue(engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount());
    }

    // Test the ball-drop fixture which decrements lives without clearing the level.
    @Test
    void testBallDropDecrementsLives() {
        // Fixture
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        // Expected results:
        // getLives() should be 2, getScore() should remain 0, isLevelCleared() should be false.
        assertEquals(2, engine.getLives());
        assertEquals(0, engine.getScore());
        assertFalse(engine.isLevelCleared(), "Level should not be cleared");
    }
}