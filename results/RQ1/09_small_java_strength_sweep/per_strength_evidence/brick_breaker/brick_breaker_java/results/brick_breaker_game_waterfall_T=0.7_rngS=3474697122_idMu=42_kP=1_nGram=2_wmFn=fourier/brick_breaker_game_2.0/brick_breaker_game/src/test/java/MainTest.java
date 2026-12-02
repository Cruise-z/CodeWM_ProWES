import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No need to assert anything here as main should return normally without an exception
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture setup
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Calls
        engine.tick(Main.Move.NONE);

        // Expected
        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertEquals(true, engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture setup
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Calls
        engine.tick(Main.Move.NONE);

        // Expected
        assertEquals(2, engine.getLives());
        assertEquals(0, engine.getScore());
        assertEquals(false, engine.isLevelCleared());
    }
}