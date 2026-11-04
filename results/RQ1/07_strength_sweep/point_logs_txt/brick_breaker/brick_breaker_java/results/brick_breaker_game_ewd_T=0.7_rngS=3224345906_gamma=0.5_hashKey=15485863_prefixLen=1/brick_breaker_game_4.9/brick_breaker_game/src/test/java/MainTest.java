/**
 * Test class for the Main entry point of the Brick Breaker game.
 * This test verifies basic runtime wiring and a small core logic check.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test to verify that the Main class can be instantiated and run without exceptions.
     * This checks basic runtime wiring.
     */
    @Test
    public void testMainInstantiationAndExecution() {
        // This test ensures that the Main class can be instantiated and executed
        // without throwing any exceptions. It's a basic wiring test.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test to verify basic core game logic functionality.
     * Checks that the Game, Paddle, Ball, and Brick objects can be created
     * and that their basic methods can be called without exceptions.
     */
    @Test
    public void testBasicCoreLogic() {
        // Create instances of core game components
        Game game = new Game();
        Paddle paddle = new Paddle();
        Ball ball = new Ball();
        Brick brick = new Brick();

        // Verify that objects are properly initialized
        assertNotNull(game);
        assertNotNull(paddle);
        assertNotNull(ball);
        assertNotNull(brick);

        // Verify that basic methods can be called without exceptions
        assertDoesNotThrow(() -> {
            paddle.move();
            ball.move();
            ball.bounce();
            brick.destroy();
        });

        // Verify that the brick is properly destroyed
        assertTrue(brick.isDestroyed());
    }
}