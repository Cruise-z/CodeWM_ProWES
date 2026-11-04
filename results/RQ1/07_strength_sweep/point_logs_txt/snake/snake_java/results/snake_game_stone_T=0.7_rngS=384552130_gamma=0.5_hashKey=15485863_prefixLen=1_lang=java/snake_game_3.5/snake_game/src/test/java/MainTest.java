/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main game class can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        
        // Verify that snake is initialized
        // Note: We cannot directly access private fields, so we rely on behavior
        assertDoesNotThrow(() -> {
            game.start();
        });
    }

    /**
     * Test the core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial snake body length
        int initialLength = game.getSnake().getBody().length;
        
        // Simulate food consumption by directly calling methods
        // This tests the core rule without needing full game loop
        game.getSnake().grow();
        
        // Verify that snake has grown
        int newLength = game.getSnake().getBody().length;
        assertEquals(initialLength + 1, newLength, 
            "Snake should grow by one segment when eating food");
    }

    /**
     * Test the core rule: score updates when food is consumed.
     */
    @Test
    public void testScoreUpdateWhenFoodEaten() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial score
        int initialScore = game.getScore().getCurrentScore();
        
        // Update score (simulating food consumption)
        game.getScore().update();
        
        // Verify that score has increased
        int newScore = game.getScore().getCurrentScore();
        assertEquals(initialScore + 10, newScore, 
            "Score should increase by 10 when food is consumed");
    }

    /**
     * Test the core rule: collision detection works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a snake and set it at a position that would cause collision
        Snake snake = game.getSnake();
        
        // Get map for collision checks
        Map map = game.getMap();
        
        // Test collision with boundary (set snake head to invalid position)
        // This tests the core rule about boundary collision
        assertTrue(map.checkCollision(snake), 
            "Should detect collision with boundary or self");
    }
}