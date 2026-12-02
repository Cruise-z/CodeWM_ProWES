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
        // The entrypoint simply constructs an Engine and may run a safe demo, and returns.
        // No IO, no System.exit, no exceptions by contract.
        Main.main(new String[0]);
        // No assertion necessary as the main method does not return anything and performs no I/O.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture: one brick at (5,3) with durability 1; ball at (5,4) with velocity (0,-1).
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        
        // Action: perform one tick with no movement.
        engine.tick(Main.Move.NONE);
        
        // Assertions:
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture: no bricks; ball at (5,9) with velocity (0,+1).
        engine.addBrick(5, 3, 1); // Adding a brick initially and clearing it
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        
        // Action: perform one tick with no movement.
        engine.tick(Main.Move.NONE);
        
        // Assertions:
        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
    }
}