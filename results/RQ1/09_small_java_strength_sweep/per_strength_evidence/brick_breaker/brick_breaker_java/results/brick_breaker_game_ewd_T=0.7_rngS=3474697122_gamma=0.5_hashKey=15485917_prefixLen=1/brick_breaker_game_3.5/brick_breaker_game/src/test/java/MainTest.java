import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        Main main = new Main();
        Main.Engine engine = main.new Engine();
        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE); // Ball hits brick, score = 100, lives = 3, levelCleared = true
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE); // Ball falls off bottom, lives = 2, score = 0, levelCleared = false

        assertEquals(100, engine.getScore());
        assertEquals(2, engine.getLives());
        assertFalse(engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main().new Engine();
        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE); // Ball hits brick, score = 100, lives = 3, levelCleared = true

        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertTrue(engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main().new Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE); // Ball falls off bottom, lives = 2, score = 0, levelCleared = false

        assertEquals(0, engine.getScore());
        assertEquals(2, engine.getLives());
        assertFalse(engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }
}