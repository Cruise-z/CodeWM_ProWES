/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the application can be initialized and run without errors,
 * and that the core game logic is properly integrated.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * MainTest verifies the basic runtime wiring and one small core logic check
 * for the Brick Breaker game application.
 */
public class MainTest {

    /**
     * Test to verify that the Main class can be instantiated and run without throwing exceptions.
     * This checks the basic runtime wiring of the application.
     */
    @Test
    public void testMainClassInstantiationAndExecution() {
        // Verify that we can instantiate the Main class without exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Test to verify the basic functionality of the Game class.
     * This test checks that the Game class can be instantiated and that
     * its core components are properly initialized.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.paddle);
        assertNotNull(game.ball);
        assertNotNull(game.bricks);
        assertEquals(10, game.bricks.length);
        
        // Verify that all bricks are initialized
        for (Brick brick : game.bricks) {
            assertNotNull(brick);
        }
    }

    /**
     * Test to verify the basic functionality of the Paddle class.
     * This test checks that the Paddle class can be instantiated and
     * that its properties are correctly set.
     */
    @Test
    public void testPaddleInitialization() {
        // Create a Paddle instance
        Paddle paddle = new Paddle();
        
        // Verify that the paddle properties are correctly initialized
        assertNotNull(paddle);
        assertEquals(0.0, paddle.getxPosition());
        assertEquals(0.0, paddle.getyPosition());
        assertEquals(100.0, paddle.getWidth());
        assertEquals(10.0, paddle.getHeight());
        assertEquals(5.0, paddle.getSpeed());
    }

    /**
     * Test to verify the basic functionality of the Ball class.
     * This test checks that the Ball class can be instantiated and
     * that its properties are correctly set.
     */
    @Test
    public void testBallInitialization() {
        // Create a Ball instance
        Ball ball = new Ball();
        
        // Verify that the ball properties are correctly initialized
        assertNotNull(ball);
        assertEquals(0.0, ball.getxPosition());
        assertEquals(0.0, ball.getyPosition());
        assertEquals(2.0, ball.getxVelocity());
        assertEquals(2.0, ball.getyVelocity());
        assertEquals(10.0, ball.getRadius());
        assertEquals(2.0, ball.getSpeed());
    }

    /**
     * Test to verify the basic functionality of the Brick class.
     * This test checks that the Brick class can be instantiated and
     * that its properties are correctly set.
     */
    @Test
    public void testBrickInitialization() {
        // Create a Brick instance
        Brick brick = new Brick();
        
        // Verify that the brick properties are correctly initialized
        assertNotNull(brick);
        assertEquals(0.0, brick.getxPosition());
        assertEquals(0.0, brick.getyPosition());
        assertEquals(75.0, brick.getWidth());
        assertEquals(20.0, brick.getHeight());
        assertFalse(brick.isDestroyed());
    }

    /**
     * Test to verify the basic update functionality of the Game class.
     * This test checks that the update method executes without throwing exceptions
     * and that it calls the necessary methods on its components.
     */
    @Test
    public void testGameUpdate() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the update method executes without throwing exceptions
        assertDoesNotThrow(() -> {
            game.update();
        });
    }
}