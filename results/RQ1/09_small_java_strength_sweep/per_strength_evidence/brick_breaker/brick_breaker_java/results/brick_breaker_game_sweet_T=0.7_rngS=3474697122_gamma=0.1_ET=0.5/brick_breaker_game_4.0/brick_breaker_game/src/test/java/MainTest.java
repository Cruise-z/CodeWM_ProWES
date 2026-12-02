import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Execute the main method entry point
        Main.main(new String[0]);
        
        // Verify that the main method completes successfully without exceptions
        // Note: Since main does not return anything and does not throw exceptions in a controlled manner in this setup,
        //       we are only confirming no exceptions occur by running the method in a controlled way.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Construct and reset a new game engine
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear bricks and add a single brick with durability 1 at position (5,3)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);

        // Place the ball at (5,4) with velocity (0,-1)
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Verify the expected outcomes after the tick
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting the single brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the single brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Construct and reset a new game engine
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear bricks to ensure no additional bricks interfere
        engine.clearBricks();

        // Place the ball at (5,9) with velocity (0,1)
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Verify the expected outcomes after the tick
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball hits the bottom");
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball hits the bottom");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared as no bricks were hit");
    }
}