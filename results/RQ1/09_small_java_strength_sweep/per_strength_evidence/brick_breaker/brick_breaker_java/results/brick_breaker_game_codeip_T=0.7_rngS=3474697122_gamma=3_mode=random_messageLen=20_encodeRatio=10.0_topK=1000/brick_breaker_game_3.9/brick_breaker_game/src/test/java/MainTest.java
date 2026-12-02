import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // Test the main entrypoint behavior
    @Test
    void testMainEntrypoint() {
        // Since the main method returns normally and does no IO, we check that no exceptions are thrown.
        assertDoesNotThrow(() -> {
            Main.main(new String[0]);
        });
    }

    // Test the brick-hit fixture: one tick should yield +100 score, lives unchanged, levelCleared true, brick count zero
    @Test
    void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick.");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick.");
        assertTrue(engine.isLevelCleared(), "Level should be cleared as the last brick was hit and removed.");
        assertEquals(0, engine.getBrickCount(), "There should be no bricks remaining after hitting the brick.");
    }

    // Test the ball-drop crossing-bottom fixture: one tick should decrement lives to 2, score should remain 0, levelCleared should remain false
    @Test
    void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(0, engine.getScore(), "Score should remain 0 after the ball falls off the screen.");
        assertEquals(2, engine.getLives(), "Lives should decrement to 2 after the ball falls off the screen.");
        assertFalse(engine.isLevelCleared(), "Level should not be cleared as the ball dropped without breaking any bricks.");
        assertEquals(0, engine.getBrickCount(), "There should be no bricks as none were added to the game.");
    }
}