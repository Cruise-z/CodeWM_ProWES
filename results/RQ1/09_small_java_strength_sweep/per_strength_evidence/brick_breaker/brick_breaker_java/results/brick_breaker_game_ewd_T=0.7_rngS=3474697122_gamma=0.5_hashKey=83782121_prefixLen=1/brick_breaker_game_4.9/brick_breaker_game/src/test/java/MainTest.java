import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {
    @Test
    void testMainEntrypoint() {
        Main.main(new String[0]);  // Main returns normally without any exceptions
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        
        engine.tick(Main.Move.NONE);
        
        assertEquals(100, engine.getScore(), "Expected score to be incremented by 100 after hitting the brick");
        assertEquals(3, engine.getLives(), "Expected lives to stay 3 after hitting the brick");
        assertEquals(true, engine.isLevelCleared(), "Expected level to be cleared");
        assertEquals(0, engine.getBrickCount(), "Expected no bricks left on board");
    }

    @Test
    void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        
        engine.tick(Main.Move.NONE);
        
        assertEquals(2, engine.getLives(), "Expected lives to be decremented by 1");
        assertEquals(0, engine.getScore(), "Expected score to stay 0 after ball drop");
        assertEquals(false, engine.isLevelCleared(), "Expected level to be false after ball drop");
    }
}