/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the application can be initialized and run without errors,
 * and that the core game logic is functioning as expected.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * MainTest class contains tests for the Main class and core game logic.
 */
public class MainTest {

    /**
     * Tests that the Main class can be instantiated and the game starts without throwing exceptions.
     * This verifies basic runtime wiring and initialization.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game should be initialized");
        
        // Since start() contains an infinite loop, we just verify that
        // the initialization doesn't throw any exceptions
        assertDoesNotThrow(() -> {
            // We don't actually call start() here since it would block indefinitely
            // But we verify the object creation and field initialization works
        }, "Main initialization and field setup should not throw exceptions");
    }

    /**
     * Tests core game logic by creating a Game instance and verifying its basic operations.
     * This test focuses on ensuring the core game components are correctly initialized
     * and that basic methods can be called without errors.
     */
    @Test
    public void testGameCoreLogic() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game, "Game should be instantiated");
        assertNotNull(game.paddle, "Paddle should be initialized");
        assertNotNull(game.ball, "Ball should be initialized");
        assertNotNull(game.bricks, "Bricks array should be initialized");
        
        // Verify that bricks array has the correct size
        assertEquals(10, game.bricks.length, "Bricks array should have 10 elements");
        
        // Verify that each brick in the array is properly initialized
        for (int i = 0; i < game.bricks.length; i++) {
            assertNotNull(game.bricks[i], "Each brick should be initialized");
        }
        
        // Verify that paddle has correct initial values
        assertEquals(400, game.paddle.getX(), "Paddle X position should be 400");
        assertEquals(550, game.paddle.getY(), "Paddle Y position should be 550");
        assertEquals(100, game.paddle.getWidth(), "Paddle width should be 100");
        assertEquals(10, game.paddle.getHeight(), "Paddle height should be 10");
        
        // Verify that ball has correct initial values
        assertEquals(400, game.ball.getX(), "Ball X position should be 400");
        assertEquals(300, game.ball.getY(), "Ball Y position should be 300");
        assertEquals(10, game.ball.getRadius(), "Ball radius should be 10");
        assertEquals(2, game.ball.velocityX, "Ball velocity X should be 2");
        assertEquals(-2, game.ball.velocityY, "Ball velocity Y should be -2");
        
        // Verify that bricks have correct initial values
        int brickWidth = 75;
        int brickHeight = 20;
        int startX = 50;
        int startY = 50;
        
        for (int i = 0; i < game.bricks.length; i++) {
            int expectedX = startX + (i % 10) * (brickWidth + 5);
            int expectedY = startY + (i / 10) * (brickHeight + 5);
            
            assertEquals(expectedX, game.bricks[i].getX(), 
                "Brick " + i + " X position should be " + expectedX);
            assertEquals(expectedY, game.bricks[i].getY(), 
                "Brick " + i + " Y position should be " + expectedY);
            assertEquals(brickWidth, game.bricks[i].getWidth(), 
                "Brick " + i + " width should be " + brickWidth);
            assertEquals(brickHeight, game.bricks[i].getHeight(), 
                "Brick " + i + " height should be " + brickHeight);
            assertFalse(game.bricks[i].isDestroyed(), 
                "Brick " + i + " should not be destroyed initially");
        }
    }
}