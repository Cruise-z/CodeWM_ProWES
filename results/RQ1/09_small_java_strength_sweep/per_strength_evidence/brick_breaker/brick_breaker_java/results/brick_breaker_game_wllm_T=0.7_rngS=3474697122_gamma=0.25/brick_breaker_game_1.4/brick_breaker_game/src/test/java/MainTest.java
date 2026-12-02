import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main completes without exceptions
        Main.main(new String[0]);
        // No assertions needed as the main method should return normally without exceptions
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Add a brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Set ball at (5,4) with velocity (0,-1)
        engine.tick(Main.Move.NONE); // Perform one tick with no paddle movement

        // Assertions
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting the brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Set ball at (5,9) with velocity (0,1)
        engine.tick(Main.Move.NONE); // Perform one tick with no paddle movement

        // Assertions
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball drop");
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball drop");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after ball drop");
    }
}