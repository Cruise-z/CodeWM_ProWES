import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Execute the main method, which should run a safe demo and return normally without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture: fresh Engine; call reset(); clearBricks(); addBrick(5,3,1); setBall(5,4,0,-1)
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Actions: tick with no move
        engine.tick(Main.Move.NONE);

        // Expected:
        // - score = 100
        // - lives = 3
        // - levelCleared = true
        // - brickCount = 0
        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertEquals(true, engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture: fresh Engine; call reset(); clearBricks(); setBall(5,9,0,1)
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Actions: tick with no move
        engine.tick(Main.Move.NONE);

        // Expected:
        // - lives = 2
        // - score = 0
        // - levelCleared = false
        assertEquals(2, engine.getLives());
        assertEquals(0, engine.getScore());
        assertEquals(false, engine.isLevelCleared());
    }
}