import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No need to check any specific behavior, just ensure it does not throw an exception
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup fixture
        engine.addBrick(5, 3, 1); // One brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Ball at (5,4) with velocity (0,-1)

        // Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Assertions to verify the expected state
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should be 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup fixture
        engine.clearBricks(); // No bricks on board
        engine.setBall(5, 9, 0, 1); // Ball at (5,9) with velocity (0,+1)

        // Perform one tick with no movement
        engine.tick(Main.Move.NONE);

        // Assertions to verify the expected state
        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertEquals(0, engine.getScore(), "Score should be 0");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
    }
}