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
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Test basic snake movement functionality.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        java.awt.Point initialHead = snake.getHead();
        assertNotNull(initialHead, "Initial head position should not be null");
        
        // Move the snake
        snake.move();
        
        // Verify head position changed
        java.awt.Point newHead = snake.getHead();
        assertNotNull(newHead, "New head position should not be null");
        assertNotEquals(initialHead, newHead, "Head position should change after moving");
    }

    /**
     * Test that snake can grow when food is consumed.
     */
    @Test
    public void testSnakeGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial body size
        int initialSize = snake.getBody().size();
        assertTrue(initialSize > 0, "Initial snake body should have segments");
        
        // Grow the snake
        snake.grow();
        
        // Verify body size increased
        int newSize = snake.getBody().size();
        assertEquals(initialSize + 1, newSize, "Snake body should grow by one segment");
    }

    /**
     * Test basic food generation.
     */
    @Test
    public void testFoodGeneration() {
        // Create food and map instances
        Food food = new Food();
        Map map = new Map();
        
        // Generate food
        food.generate(map);
        
        // Verify food position is set
        java.awt.Point position = food.getPosition();
        assertNotNull(position, "Food position should not be null after generation");
    }

    /**
     * Test basic score update functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        assertEquals(0, initialScore, "Initial score should be zero");
        
        // Update score
        score.update();
        
        // Verify score increased
        int updatedScore = score.getCurrentScore();
        assertEquals(10, updatedScore, "Score should increase by 10 points");
    }

    /**
     * Test map boundary checking.
     */
    @Test
    public void testMapBoundaryCheck() {
        // Create map instance
        Map map = new Map();
        
        // Create a snake near the boundary
        Snake snake = new Snake();
        
        // Move snake to boundary
        snake.setDirection(Direction.UP);
        for (int i = 0; i < 15; i++) {
            snake.move();
        }
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        assertTrue(collision, "Snake should collide with boundary");
    }
}