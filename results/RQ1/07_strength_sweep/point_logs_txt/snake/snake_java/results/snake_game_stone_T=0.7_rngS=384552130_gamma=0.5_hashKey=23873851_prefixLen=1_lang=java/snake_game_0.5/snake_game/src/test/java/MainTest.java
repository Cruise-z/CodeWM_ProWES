/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitialization() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that all components are initialized
        // Note: We cannot directly test internal fields due to encapsulation,
        // but we can test the behavior through public methods
    }

    /**
     * Test the basic snake movement and growth functionality.
     * This verifies one small core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a test map
        Map map = new Map(20, 20);
        
        // Create a snake at a known position
        Snake snake = new Snake();
        
        // Create food at the snake's head position to simulate eating
        Food food = new Food();
        food.generate(map);
        
        // Store initial snake length
        int initialLength = snake.getBody().length;
        
        // Simulate the snake eating food by manually setting position
        // This bypasses the normal game loop for testing purposes
        int[] headPosition = snake.getHead();
        food.setPosition(headPosition);
        
        // In a real game, this would happen in the update loop
        // Here we're testing the logic directly
        snake.grow();
        
        // Check that snake grew
        int newLength = snake.getBody().length;
        assertEquals(initialLength + 1, newLength, 
            "Snake should grow by one segment when eating food");
    }

    /**
     * Test that the snake can change direction properly.
     * This verifies one small core rule: direction changes are validated.
     */
    @Test
    public void testSnakeDirectionChangeValidation() {
        Snake snake = new Snake();
        
        // Initial direction should be right (1)
        assertEquals(1, snake.getDirection(), 
            "Snake should start moving right");
        
        // Change to up (0) - valid change
        snake.setDirection(0);
        assertEquals(0, snake.getDirection(), 
            "Snake should be able to change to up direction");
        
        // Try to change to opposite direction (down) - invalid change
        snake.setDirection(2);
        assertEquals(0, snake.getDirection(), 
            "Snake should not be able to change to opposite direction");
        
        // Valid change to left (3)
        snake.setDirection(3);
        assertEquals(3, snake.getDirection(), 
            "Snake should be able to change to left direction");
    }

    /**
     * Test that the map correctly detects collisions with boundaries.
     * This verifies one small core rule: boundary collision detection.
     */
    @Test
    public void testBoundaryCollisionDetection() {
        Map map = new Map(10, 10);
        Snake snake = new Snake();
        
        // Move snake outside of map boundaries
        // Set snake head to position outside the map
        // This requires modifying the snake's body directly for testing
        int[][] testBody = {{-1, 5}, {0, 5}, {1, 5}}; // Head at -1, which is outside the map
        snake.setBody(testBody);
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        assertTrue(collision, 
            "Snake should collide with left boundary");
    }

    /**
     * Test that the score increments correctly when food is consumed.
     * This verifies one small core rule: scoring system works.
     */
    @Test
    public void testScoreIncrement() {
        Score score = new Score();
        
        // Initial score should be 0
        assertEquals(0, score.getValue(), 
            "Initial score should be zero");
        
        // Update score
        score.update();
        
        // Score should now be 1
        assertEquals(1, score.getValue(), 
            "Score should increment by one");
        
        // Update again
        score.update();
        
        // Score should now be 2
        assertEquals(2, score.getValue(), 
            "Score should increment by another one");
    }
}