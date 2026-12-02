import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // Assert that the entry point runs without exceptions
        // Since there are no side effects or output, we just ensure it completes successfully
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Expected score to be 100 after hitting a brick");
        assertEquals(3, engine.getLives(), "Expected lives to remain 3 after hitting a brick");
        assertTrue(engine.isLevelCleared(), "Expected level to be cleared after hitting the last brick");
        assertEquals(0, engine.getBrickCount(), "Expected brick count to be 0 after hitting the brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(2, engine.getLives(), "Expected lives to be decremented to 2 after ball drops below the bottom");
        assertEquals(0, engine.getScore(), "Expected score to remain 0 after ball drops below the bottom");
        assertFalse(engine.isLevelCleared(), "Expected level to not be cleared after ball drops below the bottom");
    }
}