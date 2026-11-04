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
     * This test ensures basic runtime wiring works correctly.
     */
    @Test
    public void testMainClassInstantiationAndExecution() {
        // Verify that Main class can be instantiated without exception
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Test to verify that the Game class can be instantiated and that its core components
     * are properly initialized. This test focuses on one small core logic check.
     */
    @Test
    public void testGameInitializationAndComponents() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        
        // Access the paddle through reflection to verify initialization
        try {
            java.lang.reflect.Field paddleField = Game.class.getDeclaredField("paddle");
            paddleField.setAccessible(true);
            Object paddle = paddleField.get(game);
            assertNotNull(paddle);
            
            // Access the ball through reflection to verify initialization
            java.lang.reflect.Field ballField = Game.class.getDeclaredField("ball");
            ballField.setAccessible(true);
            Object ball = ballField.get(game);
            assertNotNull(ball);
            
            // Access the bricks array through reflection to verify initialization
            java.lang.reflect.Field bricksField = Game.class.getDeclaredField("bricks");
            bricksField.setAccessible(true);
            Object bricks = bricksField.get(game);
            assertNotNull(bricks);
            assertTrue(bricks instanceof Brick[]);
            
            // Verify that the bricks array has the expected size
            Brick[] bricksArray = (Brick[]) bricks;
            assertEquals(10, bricksArray.length);
            
            // Verify that all bricks in the array are initialized
            for (Brick brick : bricksArray) {
                assertNotNull(brick);
            }
        } catch (Exception e) {
            fail("Reflection access failed: " + e.getMessage());
        }
    }
}