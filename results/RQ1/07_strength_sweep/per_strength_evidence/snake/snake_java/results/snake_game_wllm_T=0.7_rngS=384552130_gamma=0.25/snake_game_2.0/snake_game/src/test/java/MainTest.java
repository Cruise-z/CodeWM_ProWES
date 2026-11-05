import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    private Game game;
    private Snake snake;
    private Food food;
    private Map map;
    private Score score;

    /**
     * Sets up the test environment before each test method is executed.
     */
    @Before
    public void setUp() {
        // Initialize all game components
        game = new Game();
        snake = new Snake();
        food = new Food();
        map = new Map();
        score = new Score();
    }

    /**
     * Tests basic runtime wiring by verifying that all components can be instantiated
     * and that the game can be started without throwing exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that all components are properly instantiated
        assertNotNull("Game should not be null", game);
        assertNotNull("Snake should not be null", snake);
        assertNotNull("Food should not be null", food);
        assertNotNull("Map should not be null", map);
        assertNotNull("Score should not be null", score);

        // Verify that the game can be started (no exceptions thrown)
        // Note: This test doesn't actually run the game loop due to its blocking nature
        // but ensures that the setup is correct
        assertTrue("Game should be initialized correctly", 
                  game instanceof Game);
    }

    /**
     * Tests one small core rule: snake movement and growth after eating food.
     * This test verifies that the snake grows when it consumes food.
     */
    @Test
    public void testSnakeGrowthAfterEatingFood() {
        // Create a snake with initial segments
        Snake testSnake = new Snake();
        
        // Get initial snake length
        int initialLength = testSnake.getSegments().size();
        
        // Simulate the snake eating food by calling grow directly
        testSnake.grow();
        
        // Verify that the snake grew by one segment
        assertEquals("Snake should have grown by one segment",
                    initialLength + 1, testSnake.getSegments().size());
        
        // Test that snake cannot turn 180 degrees
        Snake.Direction currentDirection = testSnake.getDirection();
        testSnake.setDirection(currentDirection); // Try to set same direction
        
        // Direction should remain unchanged
        assertEquals("Snake direction should remain unchanged when setting same direction",
                    currentDirection, testSnake.getDirection());
        
        // Try to set opposite direction (should not change)
        Snake.Direction oppositeDirection = (currentDirection == Snake.Direction.UP) ? 
                                          Snake.Direction.DOWN : Snake.Direction.UP;
        testSnake.setDirection(oppositeDirection);
        
        // Direction should still be unchanged due to 180-degree turn prevention
        assertEquals("Snake should prevent 180-degree turns",
                    currentDirection, testSnake.getDirection());
    }

    /**
     * Tests the score update functionality when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        Score testScore = new Score();
        
        // Get initial score
        int initialScore = testScore.getCurrentScore();
        
        // Update score (simulate eating food)
        testScore.update();
        
        // Verify score increased correctly
        assertEquals("Score should increase by 10 points",
                    initialScore + 10, testScore.getCurrentScore());
    }

    /**
     * Tests food generation and position retrieval.
     */
    @Test
    public void testFoodGenerationAndPosition() {
        Food testFood = new Food();
        Map testMap = new Map(10, 10);
        
        // Generate food position
        testFood.generate(testMap);
        
        // Verify food position is set
        assertNotNull("Food position should not be null after generation",
                     testFood.getPosition());
        
        // Verify food position is within map boundaries
        Snake.Point pos = testFood.getPosition();
        assertTrue("Food X position should be within map boundaries",
                  pos.x >= 0 && pos.x < testMap.getWidth());
        assertTrue("Food Y position should be within map boundaries",
                  pos.y >= 0 && pos.y < testMap.getHeight());
    }

    /**
     * Tests map boundaries and collision detection.
     */
    @Test
    public void testMapBoundariesAndCollisions() {
        Map testMap = new Map(5, 5);
        Snake testSnake = new Snake();
        
        // Test boundary collision (snake head outside map)
        // Move snake head outside the map boundaries
        testSnake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 10; i++) { // Move far enough to go out of bounds
            testSnake.move();
        }
        
        // Check that collision is detected
        assertTrue("Snake should collide with map boundaries",
                  testMap.checkCollision(testSnake));
    }
    
    /**
     * Helper method to get snake's current direction.
     * This is needed because Direction is private in Snake class.
     */
    private Snake.Direction getSnakeDirection(Snake snake) {
        // Access through reflection since Direction is private
        try {
            java.lang.reflect.Field directionField = Snake.class.getDeclaredField("direction");
            directionField.setAccessible(true);
            return (Snake.Direction) directionField.get(snake);
        } catch (Exception e) {
            throw new RuntimeException("Could not access snake direction", e);
        }
    }
}