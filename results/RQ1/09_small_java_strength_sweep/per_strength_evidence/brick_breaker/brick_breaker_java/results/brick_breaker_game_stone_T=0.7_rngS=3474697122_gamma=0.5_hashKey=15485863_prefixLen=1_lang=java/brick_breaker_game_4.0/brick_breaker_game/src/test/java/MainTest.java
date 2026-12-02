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
        // This test simply checks that the main method runs without throwing any exceptions.
        Main.main(new String[0]);
        assertEquals(3, engine.getLives(), "Lives should be initialized to 3");
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Score should be 100 after hitting a brick");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting a brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after removing last brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after removing last brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(2, engine.getLives(), "Lives should be 2 after dropping the ball at the bottom");
        assertEquals(0, engine.getScore(), "Score should be 0 after dropping the ball at the bottom without hitting a brick");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared without removing a brick");
    }
}