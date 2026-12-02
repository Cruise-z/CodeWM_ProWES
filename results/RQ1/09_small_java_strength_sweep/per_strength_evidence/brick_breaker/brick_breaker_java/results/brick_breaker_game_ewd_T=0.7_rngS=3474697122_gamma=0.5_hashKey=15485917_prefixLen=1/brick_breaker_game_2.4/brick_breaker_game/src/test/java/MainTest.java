import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test simply checks that the main method runs without throwing any exceptions
        Main.main(new String[]{});
        // Since we don't expect any output and the method returns normally without exceptions, this is sufficient.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        
        engine.tick(Main.Move.NONE);
        
        assertEquals(100, engine.getScore(), "Expected score to be 100");
        assertEquals(3, engine.getLives(), "Expected lives to remain 3");
        assertTrue(engine.isLevelCleared(), "Expected level to be cleared");
        assertEquals(0, engine.getBrickCount(), "Expected brick count to be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        
        engine.tick(Main.Move.NONE);
        
        assertEquals(2, engine.getLives(), "Expected lives to be decremented to 2");
        assertEquals(0, engine.getScore(), "Expected score to remain 0");
        assertFalse(engine.isLevelCleared(), "Expected level to not be cleared");
    }
}