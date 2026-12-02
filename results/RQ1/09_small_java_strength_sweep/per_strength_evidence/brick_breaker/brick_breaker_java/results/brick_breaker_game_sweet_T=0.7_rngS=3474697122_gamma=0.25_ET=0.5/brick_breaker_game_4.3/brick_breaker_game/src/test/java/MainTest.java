import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main completes successfully without exceptions.
        Main.main(new String[0]);
        // No assertions needed; just testing that the entry point method returns
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup: Create an engine instance, reset, clear bricks, add one brick, set ball position, and take a tick
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place a brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Place the ball at (5,4) moving upwards
        engine.tick(Main.Move.NONE); // Advance one tick without moving the paddle

        // Verify results
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after removing the last brick");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left after clearing the level");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: Create an engine instance, reset, clear bricks, set ball position near the bottom, and take a tick
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place the ball at (5,9) moving downwards
        engine.tick(Main.Move.NONE); // Advance one tick without moving the paddle

        // Verify results
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after falling below the bottom");
        assertEquals(0, engine.getScore(), "Score should remain 0 after falling below the bottom");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared when ball falls below the bottom without hitting any bricks");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left after clearing the level");
    }
}