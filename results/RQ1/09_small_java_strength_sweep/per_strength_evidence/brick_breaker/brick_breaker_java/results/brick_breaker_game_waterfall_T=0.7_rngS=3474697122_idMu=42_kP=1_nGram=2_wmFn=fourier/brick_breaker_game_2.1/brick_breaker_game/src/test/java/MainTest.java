import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main() runs without throwing an exception.
        Main.main(new String[0]);
        // Since Main.main() doesn't return anything or throw exceptions under normal conditions,
        // this test simply calls the method to ensure it completes successfully.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture: Fresh Engine, reset(), clearBricks(), addBrick(5,3,1), setBall(5,4,0,-1)
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Calls: tick(Move.NONE)
        engine.tick(Main.Move.NONE);

        // Expected: getScore()=100, getLives()=3, isLevelCleared()=true, getBrickCount()=0
        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertEquals(true, engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture: Fresh Engine, reset(), clearBricks(), setBall(5,9,0,1)
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Calls: tick(Move.NONE)
        engine.tick(Main.Move.NONE);

        // Expected: getLives()=2, getScore()=0, isLevelCleared()=false
        assertEquals(2, engine.getLives());
        assertEquals(0, engine.getScore());
        assertEquals(false, engine.isLevelCleared());
    }
}