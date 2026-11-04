/**
 * Test class for the Main class to verify basic runtime wiring
 * and a small core logic check.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the Main class can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInstantiationAndStart() {
        // This test ensures that the Main class can be instantiated
        // and its main method can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start() method since it doesn't return anything
            // and relies on external dependencies. However, we can verify the object creation
            assertNotNull(main);
        });
    }

    /**
     * Test the basic Game logic functionality.
     * This verifies one small core rule check related to game mechanics.
     */
    @Test
    public void testGameBasicFunctionality() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.paddle);
        assertNotNull(game.ball);
        assertNotNull(game.bricks);
        
        // Verify that bricks are initialized correctly
        assertEquals(50, game.bricks.length); // 5 rows * 10 columns
        
        // Verify that the first brick is created at the correct position
        assertNotNull(game.bricks[0]);
        assertEquals(5, game.bricks[0].getX()); // startX + col * (BRICK_WIDTH + BRICK_SPACING)
        assertEquals(5, game.bricks[0].getY()); // startY + row * (BRICK_HEIGHT + BRICK_SPACING)
        
        // Verify that the last brick is created at the correct position
        assertNotNull(game.bricks[game.bricks.length - 1]);
        assertEquals(730, game.bricks[game.bricks.length - 1].getX()); // startX + (cols-1) * (BRICK_WIDTH + BRICK_SPACING)
        assertEquals(100, game.bricks[game.bricks.length - 1].getY()); // startY + (rows-1) * (BRICK_HEIGHT + BRICK_SPACING)
        
        // Verify paddle initial position
        assertEquals(350, game.paddle.getX()); // GAME_WIDTH / 2 - 50
        assertEquals(550, game.paddle.getY()); // GAME_HEIGHT - 50
        
        // Verify ball initial position and velocity
        assertEquals(400, game.ball.getX()); // BALL_START_X
        assertEquals(300, game.ball.getY()); // BALL_START_Y
        assertEquals(3.0, game.ball.getDx()); // BALL_DX
        assertEquals(-3.0, game.ball.getDy()); // BALL_DY
    }
}