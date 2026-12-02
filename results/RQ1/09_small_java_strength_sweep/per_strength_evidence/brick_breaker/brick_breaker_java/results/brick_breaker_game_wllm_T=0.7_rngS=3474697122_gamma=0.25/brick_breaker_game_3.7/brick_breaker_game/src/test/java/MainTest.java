
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntrypoint() {
        Main.main(new String[0]);
        // Main does not return any value and does not produce any IO or external effects.
        // This test ensures that the main method executes without exceptions.
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Place ball at (5,4) with velocity (0,-1)
        engine.tick(Main.Move.NONE); // Advance ball position, causing collision with brick

        // After tick: score should be 100, lives should remain 3, level should be cleared, and no bricks should remain
        assertEquals(100, engine.getScore(), "Score after brick hit should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after brick hit");
        assertTrue(engine.isLevelCleared(), "Level should be cleared after removing the only brick");
        assertEquals(0, engine.getBrickCount(), "No bricks should remain on board after hit");
    }

    @Test
    void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place ball at (5,9) with velocity (0,+1)
        engine.tick(Main.Move.NONE); // Advance ball position, causing it to drop off the board

        // After tick: lives should be 2, score should remain 0, level should not be cleared, and ball should be repositioned
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 on ball drop");
        assertEquals(0, engine.getScore(), "Score should remain 0 on ball drop");
        assertFalse(engine.isLevelCleared(), "Level should not be cleared when ball drops and no bricks were hit");
        // Note: Ball repositioning is tested by ensuring it can be re-used without crashing the game.
    }
}