
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main completes without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup: Create an engine and place a brick that can be hit by the ball
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place a brick at (5, 3) with durability 1
        engine.setBall(5, 4, 0, -1); // Place the ball at (5, 4) moving upwards

        // Execute: Perform one tick with no move
        engine.tick(Main.Move.NONE);

        // Verify: After the tick, score should be 100, level should be cleared, lives should remain 3, and brick count should be 0
        assertEquals(100, engine.getScore(), "Score after brick hit should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after brick hit");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after removing the last brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after removing the last brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup: Create an engine and place the ball at the edge of the board
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place the ball at (5, 9) moving downwards

        // Execute: Perform one tick with no move
        engine.tick(Main.Move.NONE);

        // Verify: After the tick, lives should be decremented to 2, score should remain 0, level should not be cleared, and brick count should remain 0
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball drop");
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball drop");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after ball drop with no bricks");
        assertEquals(0, engine.getBrickCount(), "Brick count should remain 0 after ball drop with no bricks");
    }
}