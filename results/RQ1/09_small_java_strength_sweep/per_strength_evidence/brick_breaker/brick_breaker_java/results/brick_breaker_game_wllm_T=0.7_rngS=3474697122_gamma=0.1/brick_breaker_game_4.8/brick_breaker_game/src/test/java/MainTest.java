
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
        // Running Main.main with empty args
        Main.main(new String[]{});
        // Verify that the main method returns normally without any exception
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Score after breaking one brick should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain unchanged after breaking one brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared when the last brick is broken");
        assertEquals(0, engine.getBrickCount(), "Brick count should be zero after breaking one brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(2, engine.getLives(), "Lives should be decremented by one when the ball hits the bottom");
        assertEquals(0, engine.getScore(), "Score should remain unchanged when the ball hits the bottom");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared when lives are only decremented due to ball drop");
    }
}