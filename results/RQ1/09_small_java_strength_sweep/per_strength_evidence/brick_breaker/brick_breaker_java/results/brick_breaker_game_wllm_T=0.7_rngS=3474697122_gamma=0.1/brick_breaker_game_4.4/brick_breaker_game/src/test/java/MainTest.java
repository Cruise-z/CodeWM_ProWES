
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
        // No IO or exceptions is ensured by the architecture
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Score after brick hit should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after brick hit");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared when the last brick is hit and removed");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after clearing the level");
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(0, engine.getScore(), "Score after ball drop should remain 0");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 on ball drop");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared when no bricks are hit and removed");
    }
}