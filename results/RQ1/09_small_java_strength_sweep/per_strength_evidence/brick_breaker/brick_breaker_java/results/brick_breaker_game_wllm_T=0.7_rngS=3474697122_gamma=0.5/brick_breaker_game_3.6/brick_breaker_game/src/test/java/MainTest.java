import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // No-IO demo path should return normally without an exception.
        Main.main(new String[]{});  
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup: one brick and the ball directly above it moving down.
        engine.setBall(5, 4, 0, -1); 
        engine.addBrick(5, 3, 1);

        // Act: tick one time.
        engine.tick(Main.Move.NONE);

        // Assert: brick is hit and destroyed.
        assertEquals(100, engine.getScore(), "Score after hitting brick should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain at 3 after hitting brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting and destroying a single brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting and destroying a single brick");
    }

    @Test
    void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup: no bricks and the ball directly over the bottom border moving down.
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Act: tick one time.
        engine.tick(Main.Move.NONE);

        // Assert: ball goes out of the board.
        assertEquals(2, engine.getLives(), "Lives should be 2 after a single ball drop");
        assertEquals(0, engine.getScore(), "Score should remain at 0 after a single ball drop");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after a single ball drop without hitting bricks");
    }
}