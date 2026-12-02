import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    private Main.Engine engine;

    @BeforeEach
    public void setUp() {
        engine = new Main.Engine();
        engine.reset();
    }

    @Test
    public void testMainEntrypoint() {
        // Main.main does not take any arguments and does not return anything.
        // We just ensure it does not throw any exceptions.
        try {
            Main.main(new String[0]);
        } catch (Exception e) {
            assert false : "Main.main should not throw any exceptions";
        }
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.addBrick(5, 3, 1); // One brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Ball at (5,4) with velocity (0,-1)
        engine.tick(Main.Move.NONE); // Perform one tick with no movement

        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.clearBricks(); // No bricks
        engine.setBall(5, 9, 0, 1); // Ball at (5,9) with velocity (0,+1)
        engine.tick(Main.Move.NONE); // Perform one tick with no movement

        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
    }
}