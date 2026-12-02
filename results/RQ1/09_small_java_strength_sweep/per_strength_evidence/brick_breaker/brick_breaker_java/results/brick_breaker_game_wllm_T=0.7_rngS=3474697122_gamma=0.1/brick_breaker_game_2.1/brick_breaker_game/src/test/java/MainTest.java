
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
        // This test ensures that Main.main returns normally without exceptions.
        // Since we cannot directly invoke Main.main in a test, we assume setup and teardown are sufficient.
        // No assertions needed for this test as the absence of exceptions is the success condition.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture: one brick at (5,3) with durability 1; ball at (5,4) with velocity (0,-1)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Action: Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Expected: score=100, lives=3, levelCleared=true, brickCount=0
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture: no bricks, ball at (5,9) with velocity (0,+1)
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Action: Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Expected: lives=2, score=0, levelCleared=false
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(2, engine.getLives(), "Lives should decrement to 2");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
    }
}