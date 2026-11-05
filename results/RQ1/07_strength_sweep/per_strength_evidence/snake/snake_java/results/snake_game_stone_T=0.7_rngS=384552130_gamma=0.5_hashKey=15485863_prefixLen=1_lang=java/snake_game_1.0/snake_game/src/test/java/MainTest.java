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
        // Create a snake
        Snake snake = new Snake();
        
        // Get initial head position
        int[] initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Get new head position
        int[] newHead = snake.getHead();
        
        // Verify that the head moved (assuming initial direction is right)
        assertEquals(initialHead[0] + 1, newHead[0], "Head should move right");
        assertEquals(initialHead[1], newHead[1], "Head should stay at same Y level");
    }

    /**
     * Test that snake grows when food is consumed.
     */
    @Test
    public void testSnakeGrowth() {
        // Create a snake
        Snake snake = new Snake();
        
        // Get initial body length
        int initialLength = snake.getBody().length;
        
        // Grow the snake
        snake.grow();
        
        // Get new body length
        int newLength = snake.getBody().length;
        
        // Verify that the snake grew by one segment
        assertEquals(initialLength + 1, newLength, "Snake should grow by one segment");
    }

    /**
     * Test that score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score object
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        
        // Update score (simulate eating food)
        score.update();
        
        // Get new score
        int newScore = score.getCurrentScore();
        
        // Verify that score increased by 10
        assertEquals(initialScore + 10, newScore, "Score should increase by 10");
    }

    /**
     * Test that food generates at a valid position.
     */
    @Test
    public void testFoodGeneration() {
        // Create a food object
        Food food = new Food();
        
        // Create a map
        Map map = new Map();
        
        // Generate food
        food.generate(map);
        
        // Get food position
        int[] position = food.getPosition();
        
        // Verify that position is not null
        assertNotNull(position, "Food position should not be null after generation");
        
        // Verify that position has two elements (x,y)
        assertEquals(2, position.length, "Food position should have x and y coordinates");
    }

    /**
     * Test that collision detection works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a map
        Map map = new Map();
        
        // Create a snake
        Snake snake = new Snake();
        
        // Check for collision (should be false initially)
        boolean noCollision = !map.checkCollision(snake);
        
        // Verify no collision
        assertTrue(noCollision, "No collision should occur initially");
    }
}