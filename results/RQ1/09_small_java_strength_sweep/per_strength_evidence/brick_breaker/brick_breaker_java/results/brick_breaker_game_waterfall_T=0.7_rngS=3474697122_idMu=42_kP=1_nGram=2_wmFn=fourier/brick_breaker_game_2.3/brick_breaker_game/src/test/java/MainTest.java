import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main() runs without throwing an exception.
        Main.main(new String[0]);
        // Since Main.main() doesn't return anything or change global state, we can only assert it runs successfully.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture: one brick at (5,3), ball at (5,4) with velocity (0,-1)
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Calls: tick with no movement
        engine.tick(Main.Move.NONE);

        // Expected: score=100, lives=3, levelCleared=true, brickCount=0
        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertEquals(true, engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture: no bricks, ball at (5,9) with velocity (0,1)
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Calls: tick with no movement
        engine.tick(Main.Move.NONE);

        // Expected: lives=2, score=0, levelCleared=false
        assertEquals(0, engine.getScore());
        assertEquals(2, engine.getLives());
        assertEquals(false, engine.isLevelCleared());
    }
}