import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

    private Main.Engine engine;

    @BeforeEach
    public void setUp() {
        engine = new Main.Engine();
        engine.reset();
    }

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main completes without exceptions.
        // Since there's no IO, we don't have anything to assert here apart from the method call itself.
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture setup for brick-hit test
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        // Assertions
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick.");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick.");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting the brick.");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the brick.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture setup for bottom-crossing test
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        // Assertions
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball falls off the screen.");
        assertEquals(2, engine.getLives(), "Lives should decrement to 2 after ball falls off the screen.");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared when no bricks are hit.");
    }
}