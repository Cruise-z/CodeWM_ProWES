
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
        // No IO or exceptions is ensured via the absence of thrown assertions
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Score after brick hit and remove should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after brick hit and remove");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared as the last brick was removed");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after brick hit and remove");
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball drop");
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball drop");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared as no bricks were removed");
    }
}