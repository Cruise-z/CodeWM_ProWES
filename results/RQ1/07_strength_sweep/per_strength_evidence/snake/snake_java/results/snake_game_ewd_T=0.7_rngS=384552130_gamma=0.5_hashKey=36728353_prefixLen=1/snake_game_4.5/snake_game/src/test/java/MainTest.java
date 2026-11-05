import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /** The game instance to test */
    private Game game;

    /**
     * Sets up the test environment before each test method.
     */
    @Before
    public void setUp() {
        game = new Game();
    }

    /**
     * Tests that the game can be instantiated without throwing exceptions.
     */
    @Test
    public void testGameInstantiation() {
        assertNotNull("Game should be instantiated successfully", game);
    }

    /**
     * Tests that the game initializes its components correctly.
     */
    @Test
    public void testGameInitialization() {
        assertNotNull("Snake should be initialized", game.getSnake());
        assertNotNull("Food should be initialized", game.getFood());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Score should be initialized", game.getScore());
    }

    /**
     * Tests that the snake can be moved and its direction can be set.
     */
    @Test
    public void testSnakeMovementAndDirection() {
        Snake snake = game.getSnake();
        assertNotNull("Snake should not be null", snake);
        
        Snake.Direction originalDirection = snake.getDirection();
        assertEquals("Snake should start facing right", Snake.Direction.RIGHT, originalDirection);
        
        // Change direction
        snake.setDirection(Snake.Direction.UP);
        assertEquals("Snake direction should be updated", Snake.Direction.UP, snake.getDirection());
    }

    /**
     * Tests that food can be generated and its position can be retrieved.
     */
    @Test
    public void testFoodGeneration() {
        Food food = game.getFood();
        Map map = game.getMap();
        
        assertNotNull("Food should not be null", food);
        assertNotNull("Map should not be null", map);
        
        // Generate food
        food.generate(map);
        
        assertNotNull("Food position should be set after generation", food.getPosition());
        assertTrue("Food position should be within map bounds", 
                   isPositionWithinBounds(food.getPosition(), map));
    }

    /**
     * Tests that the map properly checks for collisions with walls.
     */
    @Test
    public void testWallCollisionDetection() {
        Map map = game.getMap();
        Snake snake = game.getSnake();
        
        // Move snake outside map boundaries
        snake.setDirection(Snake.Direction.LEFT);
        // Move snake left 10 times to go beyond left boundary
        for (int i = 0; i < 10; i++) {
            snake.move();
        }
        
        assertTrue("Snake should collide with left wall", map.checkCollision(snake));
    }

    /**
     * Tests that the score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        Score score = game.getScore();
        assertNotNull("Score should not be null", score);
        
        int initialScore = score.getCurrentScore();
        assertEquals("Initial score should be zero", 0, initialScore);
        
        // Simulate eating food
        score.update();
        
        assertEquals("Score should increase by 10", 10, score.getCurrentScore());
    }

    /**
     * Helper method to check if a position is within map bounds.
     *
     * @param position The position to check
     * @param map The map to check against
     * @return true if position is within bounds, false otherwise
     */
    private boolean isPositionWithinBounds(Food.Position position, Map map) {
        return position.x >= 0 && position.x < map.getWidth() &&
               position.y >= 0 && position.y < map.getHeight();
    }
}