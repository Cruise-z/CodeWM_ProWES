import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {
    @Test
    void testMainEntrypoint() {
        // No assertions needed as the main method should return normally without exceptions or IO
        Main.main(new String[0]);
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a single brick and ball to collide with that brick
        engine.addBrick(5, 3, 1);         // One brick durable at (5, 3)
        engine.setBall(5, 4, 0, -1);      // Place ball at (5, 4), moving upwards vertically

        // Perform one tick
        engine.tick(Main.Move.NONE);

        // Expected results
        assertEquals(100, engine.getScore(), "Score after hitting the only brick should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain at 3 after hitting the only brick");
        assertEquals(true, engine.isLevelCleared(), "The level should be cleared after hitting the only brick");
        assertEquals(0, engine.getBrickCount(), "There should be zero bricks left after hitting the only brick");
    }

    @Test
    void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup no bricks and ball to drop below the board
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);      // Place ball at (5, 9) just one unit above bottom, falling downwards

        // Perform one tick
        engine.tick(Main.Move.NONE);

        // Expected results
        assertEquals(0, engine.getScore(), "Score should remain at 0 since no bricks were hit");
        assertEquals(2, engine.getLives(), "Lives should be reduced from 3 to 2 after the ball hits the bottom");
        assertEquals(false, engine.isLevelCleared(), "The level should NOT be cleared when no bricks were present");
    }
}