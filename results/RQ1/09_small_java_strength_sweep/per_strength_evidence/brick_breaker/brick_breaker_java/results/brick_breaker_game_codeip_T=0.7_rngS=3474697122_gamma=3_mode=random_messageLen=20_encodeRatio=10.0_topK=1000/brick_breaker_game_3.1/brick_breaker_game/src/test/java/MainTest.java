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
        // Since there's no IO, we don't have anything to assert here, just call it.
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture setup
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Action
        engine.tick(Main.Move.NONE);

        // Assertions
        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertEquals(true, engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture setup
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Action
        engine.tick(Main.Move.NONE);

        // Assertions
        assertEquals(0, engine.getScore());
        assertEquals(2, engine.getLives());
        assertEquals(false, engine.isLevelCleared());
    }
}