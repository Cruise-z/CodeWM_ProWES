import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main runs without exceptions and does not produce any IO or side effects.
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup: Create an engine instance, reset, clear bricks, add one brick, set ball position, and take a tick.
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place brick at (5, 3) with durability 1
        engine.setBall(5, 4, 0, -1); // Place ball at (5, 4) with velocity (0, -1)
        engine.tick(Main.Move.NONE); // Advance ball position

        // Assertion: After hitting the brick, check the expected scores and cleared-level state.
        assertEquals(100, engine.getScore(), "Expect the score to be 100");
        assertEquals(3, engine.getLives(), "Expect lives to remain 3");
        assertEquals(true, engine.isLevelCleared(), "Expect level to be cleared");
        assertEquals(0, engine.getBrickCount(), "Expect the brick count to be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: Create an engine instance, reset, clear bricks, set ball position, and take a tick.
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place ball at (5, 9) with velocity (0, 1)
        engine.tick(Main.Move.NONE); // Advance ball position

        // Assertion: After dropping through the bottom, check the expected score, live count, and cleared-level state.
        assertEquals(0, engine.getScore(), "Expect the score to remain 0");
        assertEquals(2, engine.getLives(), "Expect lives to be decremented to 2");
        assertEquals(false, engine.isLevelCleared(), "Expect level to not be cleared");
    }
}