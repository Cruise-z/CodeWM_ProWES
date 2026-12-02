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

        // Setup a deterministic one tick collision scenario
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // One brick at (5, 3) with durability 1
        engine.setBall(5, 4, 0, -1); // Ball at (5, 4) with velocity (0, -1)
        engine.tick(Main.Move.NONE); // Perform one tick

        // Check the expected outcomes after the tick
        assertEquals(100, engine.getScore(), "Score after hitting brick should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after removing the only brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after removing the only brick");
    }

    @Test
    void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a deterministic one tick ball drop scenario
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Ball at (5, 9) with velocity (0, 1)
        engine.tick(Main.Move.NONE); // Perform one tick

        // Check the expected outcomes after the tick
        assertEquals(0, engine.getScore(), "Score should remain 0 after a life loss due to ball dropping off the board");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after a life loss due to ball dropping off the board");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after a life loss due to ball dropping off the board without breaking any brick");
    }
}