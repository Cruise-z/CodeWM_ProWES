import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No need to assert anything here, just ensure main completes without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Add one brick and set ball to collide with it
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        // Expected: score=100, lives=3, levelCleared=true, brickCount=0
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick.");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick.");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting the brick.");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the brick.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear bricks and set ball to drop
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        // Expected: lives=2, score=0, levelCleared=false
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball drops.");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball drops.");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after ball drops.");
    }
}