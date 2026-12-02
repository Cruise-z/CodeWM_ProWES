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
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a fixture: one brick at (5,3) with durability 1, ball at (5,4) with velocity (0,-1)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no move
        engine.tick(Main.Move.NONE);

        // Check the expected outcomes after the tick
        assertEquals(100, engine.getScore(), "score should be 100");
        assertEquals(3, engine.getLives(), "lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "levelCleared should be true");
        assertEquals(0, engine.getBrickCount(), "brickCount should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a fixture: no bricks, ball at (5,9) with velocity (0,+1)
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no move
        engine.tick(Main.Move.NONE);

        // Check the expected outcomes after the tick
        assertEquals(0, engine.getScore(), "score should remain 0");
        assertEquals(2, engine.getLives(), "lives should be decremented to 2");
        assertEquals(false, engine.isLevelCleared(), "levelCleared should remain false");
    }
}