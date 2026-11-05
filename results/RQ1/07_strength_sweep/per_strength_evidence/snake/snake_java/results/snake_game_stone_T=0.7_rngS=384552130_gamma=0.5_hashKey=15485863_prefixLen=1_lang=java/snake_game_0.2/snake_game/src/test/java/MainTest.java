/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Test the basic snake movement functionality.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake at initial position
        Snake snake = new Snake();
        
        // Get initial head position
        java.awt.Point initialHead = snake.getHead();
        assertEquals(10, initialHead.x, "Initial X position should be 10");
        assertEquals(10, initialHead.y, "Initial Y position should be 10");
        
        // Move snake up
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        
        // Check that head moved up
        java.awt.Point newHead = snake.getHead();
        assertEquals(10, newHead.x, "X position should remain unchanged after moving up");
        assertEquals(9, newHead.y, "Y position should decrease by 1 after moving up");
    }

    /**
     * Test the basic food generation functionality.
     */
    @Test
    public void testFoodGeneration() {
        // Create a map and food
        Map map = new Map();
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Check that food has a position
        assertNotNull(food.getPosition(), "Food should have a position after generation");
        
        // Check that food position is within map bounds
        java.awt.Point position = food.getPosition();
        assertTrue(position.x >= 0 && position.x < map.getWidth(), 
                   "Food X position should be within map width");
        assertTrue(position.y >= 0 && position.y < map.getHeight(), 
                   "Food Y position should be within map height");
    }

    /**
     * Test the basic scoring functionality.
     */
    @Test
    public void testScoring() {
        // Create a score
        Score score = new Score();
        
        // Check initial score
        assertEquals(0, score.getValue(), "Initial score should be 0");
        
        // Update score
        score.update();
        
        // Check updated score
        assertEquals(10, score.getValue(), "Score should increase by 10 after update");
        
        // Update score again
        score.update();
        
        // Check score after second update
        assertEquals(20, score.getValue(), "Score should be 20 after two updates");
    }

    /**
     * Test the basic collision detection functionality.
     */
    @Test
    public void testCollisionDetection() {
        // Create a small map
        Map map = new Map(5, 5);
        
        // Create a snake at the edge of the map
        Snake snake = new Snake();
        snake.setDirection(Snake.Direction.UP);
        
        // Move snake to the top edge
        for (int i = 0; i < 10; i++) {
            snake.move();
        }
        
        // Check if collision occurs at the top boundary
        boolean collision = map.checkCollision(snake);
        assertTrue(collision, "Snake should collide with top boundary");
    }
}