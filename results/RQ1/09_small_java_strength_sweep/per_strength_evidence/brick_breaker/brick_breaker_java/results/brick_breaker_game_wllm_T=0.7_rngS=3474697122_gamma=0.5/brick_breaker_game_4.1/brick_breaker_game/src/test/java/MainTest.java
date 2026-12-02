import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // No-IO Demo for testing purposes
        Main.main(new String[0]);
        // Since Main.main does not return any values or change any external states,
        // the only thing we can assert is that the method completes successfully.
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a collision with one brick
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);

        engine.tick(Main.Move.NONE); // Perform one tick

        // Expected: getScore = 100, getLives = 3, isLevelCleared = true, getBrickCount = 0
        assertEquals(100, engine.getScore(), "Score after hitting brick should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting the only brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after removing the only brick");
    }

    @Test
    void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a case for life loss due to bottom crossing
        engine.setBall(5, 9, 0, 1);

        engine.tick(Main.Move.NONE); // Perform one tick

        // Expected: getScore = 0, getLives = 2, isLevelCleared = false
        assertEquals(0, engine.getScore(), "Score should remain 0 after a life loss due to bottom crossing");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after a life loss due to bottom crossing");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after a life loss due to bottom crossing without breaking any bricks");
    }
}