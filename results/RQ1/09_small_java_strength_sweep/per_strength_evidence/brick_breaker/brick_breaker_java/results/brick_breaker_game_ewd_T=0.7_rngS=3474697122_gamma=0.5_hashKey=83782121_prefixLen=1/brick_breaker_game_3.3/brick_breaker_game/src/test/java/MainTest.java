import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // No assertions needed, just ensure Main.main() executes without exceptions
        Main.main(new String[0]);
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Expected score to be 100 after hitting the brick");
        assertEquals(3, engine.getLives(), "Expected lives to be 3 after hitting the brick");
        assertEquals(true, engine.isLevelCleared(), "Expected level to be cleared after removing the brick");
        assertEquals(0, engine.getBrickCount(), "Expected brick count to be 0 after removing the brick");
    }

    @Test
    void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(2, engine.getLives(), "Expected lives to be decremented to 2 after ball drop");
        assertEquals(0, engine.getScore(), "Expected score to be 0 after ball drop");
        assertEquals(false, engine.isLevelCleared(), "Expected level to not be cleared after ball drop");
    }
}