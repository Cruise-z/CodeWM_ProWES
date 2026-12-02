import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);  // Main returns normally without an exception.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        
        assertEquals(1, engine.getBrickCount());  // Initially, there is one brick.
        
        engine.tick(Main.Move.NONE);
        
        assertEquals(100, engine.getScore(), "Expected 100 for removing a brick");
        assertEquals(3, engine.getLives(), "Expected lives unchanged after hit");
        assertEquals(true, engine.isLevelCleared(), "Expected level to be cleared");
        assertEquals(0, engine.getBrickCount(), "Expected no remaining bricks after hit");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        
        assertEquals(3, engine.getLives(), "Expected initial 3 lives");  // Initially, there are 3 lives.
        
        engine.tick(Main.Move.NONE);
        
        assertEquals(2, engine.getLives(), "Expected lives decreased to 2 after ball drop");
        assertEquals(0, engine.getScore(), "Expected no change in score after ball drop");
        assertEquals(false, engine.isLevelCleared(), "Expected level to be false after ball drop");
    }
}