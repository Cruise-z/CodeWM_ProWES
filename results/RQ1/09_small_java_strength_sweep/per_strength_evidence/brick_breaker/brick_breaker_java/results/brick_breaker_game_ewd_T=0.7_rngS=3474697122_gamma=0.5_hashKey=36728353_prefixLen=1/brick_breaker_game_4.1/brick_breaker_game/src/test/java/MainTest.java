import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    private Main.Engine engine;

    @BeforeEach
    void setUp() {
        engine = new Main.Engine();
        engine.reset();
    }

    @Test
    void testMainEntrypoint() {
        // The entry point main does not throw any exceptions and returns normally
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        engine.addBrick(5, 3, 1); // One brick in the center
        engine.setBall(5, 4, 0, -1); // Ball positioned above brick moving downward

        engine.tick(Main.Move.NONE); // Ball hits the brick and bounces

        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    void testBallDropDecrementsLives() {
        engine.addBrick(5, 3, 1); // One brick in the center
        engine.setBall(5, 9, 0, 1); // Ball positioned at the bottom ready to drop

        engine.tick(Main.Move.NONE); // Ball falls off screen

        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
        assertEquals(1, engine.getBrickCount(), "Brick count should remain 1");
    }
}