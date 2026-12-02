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
        
        assertEquals(3, engine.getLives());
        assertEquals(0, engine.getScore());
        assertEquals(1, engine.getBrickCount());

        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertEquals(true, engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        assertEquals(3, engine.getLives());
        assertEquals(0, engine.getScore());

        engine.tick(Main.Move.NONE);

        assertEquals(2, engine.getLives());
        assertEquals(0, engine.getScore());
        assertEquals(false, engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }
}