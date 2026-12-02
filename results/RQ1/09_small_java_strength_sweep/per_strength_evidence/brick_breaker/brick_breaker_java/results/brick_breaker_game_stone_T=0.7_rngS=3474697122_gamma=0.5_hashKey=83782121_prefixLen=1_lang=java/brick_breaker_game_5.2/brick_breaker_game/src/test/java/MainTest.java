import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);  // Main returns normally without an exception.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        
        assertEquals(1, engine.getBrickCount());  // Initially one brick is present.
        assertEquals(3, engine.getLives());       // Initially 3 lives.
        assertEquals(0, engine.getScore());        // Initially score is 0.
        assertFalse(engine.isLevelCleared());

        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(),        "Expected +100 score after hit.");
        assertEquals(3, engine.getLives(),         "Expected lives unchanged after hit.");
        assertTrue(engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount(),     "Expected no remaining bricks.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        
        assertEquals(3, engine.getLives());        // Initially 3 lives.
        assertEquals(0, engine.getScore(),         // Initially score is 0.
        assertFalse(engine.isLevelCleared());

        engine.tick(Main.Move.NONE);

        assertEquals(2, engine.getLives(),         // Lives decremented after ball drop.
        assertEquals(0, engine.getScore(),         // Score stays 0.
        assertFalse(engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount(),     // No bricks removed.
    }
}