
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
        // No IO or exceptions is ensured via method calls, which we confirm with return to setup clean state.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Score after brick hit is incorrect");
        assertEquals(3, engine.getLives(), "Lives should remain unchanged after brick hit");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared when the last brick is removed");
        assertEquals(0, engine.getBrickCount(), "Brick count should be zero after clearing the level");
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(2, engine.getLives(), "A life should be lost when the ball hits the bottom");
        assertEquals(0, engine.getScore(), "Score should remain zero after ball hits bottom");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared when no bricks are removed");
    }
}