import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {
    @Test
    void testMainEntrypoint() {
        Main.main(new String[0]);
        // Main should return normally without an exception.
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup: one brick and the ball about to hit it
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // brick at (5, 3) durability 1
        engine.setBall(5, 4, 0, -1); // ball at (5, 4), moving upwards towards brick

        // Execute: tick
        engine.tick(Main.Move.NONE);

        // Verify: brick is destroyed and score/life updated accordingly, level is cleared
        assertEquals(100, engine.getScore(), "Score after hitting the only brick should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain unaffected");
        assertEquals(true, engine.isLevelCleared(), "Level is cleared after hitting the only brick");
        assertEquals(0, engine.getBrickCount(), "No bricks should remain after hitting the only one");

        // Verify: after clearing the level, further ticks don't clear the level again without adding more bricks
        engine.tick(Main.Move.NONE);
        assertEquals(false, engine.isLevelCleared(), "Further ticks without bricks should result in levelCleared being false");
    }

    @Test
    void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup: no bricks and ball about to drop off the board
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // ball at (5, 9), moving downwards

        // Execute: tick
        engine.tick(Main.Move.NONE);

        // Verify: lives decremented to 2, level is not cleared, score unaffected, repositioning occurs
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after the ball crosses the bottom border");
        assertEquals(false, engine.isLevelCleared(), "The level should remain not cleared with no bricks on board after losing lives");
        assertEquals(0, engine.getScore(), "Score should remain unaffected after losing lives without breaking bricks");

        // Verify: after losing lives due to bottom crossing, further ticks don't clear the level without adding bricks
        engine.tick(Main.Move.NONE);
        assertEquals(false, engine.isLevelCleared(), "Further ticks without bricks should result in levelCleared being false");
    }
}