import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // No assertions needed as main() should just run safely without IO or exceptions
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

        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertEquals(true, engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    @Test
    void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(2, engine.getLives());
        assertEquals(0, engine.getScore());
        assertEquals(false, engine.isLevelCleared());
    }
}