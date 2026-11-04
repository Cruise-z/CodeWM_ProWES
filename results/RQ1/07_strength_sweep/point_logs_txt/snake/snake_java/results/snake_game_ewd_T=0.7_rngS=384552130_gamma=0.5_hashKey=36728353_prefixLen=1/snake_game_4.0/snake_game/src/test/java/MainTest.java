import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Protocol test for the Snake game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    private Game game;
    private Snake snake;
    private Food food;
    private Map map;
    private Score score;

    /**
     * Sets up the test environment before each test.
     */
    @Before
    public void setUp() {
        game = new Game();
        snake = new Snake();
        food = new Food();
        map = new Map();
        score = new Score();
    }

    /**
     * Test that the game can be instantiated without errors.
     */
    @Test
    public void testGameInstantiation() {
        assertNotNull(game);
    }

    /**
     * Test that the snake can be instantiated without errors.
     */
    @Test
    public void testSnakeInstantiation() {
        assertNotNull(snake);
    }

    /**
     * Test that the food can be instantiated without errors.
     */
    @Test
    public void testFoodInstantiation() {
        assertNotNull(food);
    }

    /**
     * Test that the map can be instantiated without errors.
     */
    @Test
    public void testMapInstantiation() {
        assertNotNull(map);
    }

    /**
     * Test that the score can be instantiated without errors.
     */
    @Test
    public void testScoreInstantiation() {
        assertNotNull(score);
    }

    /**
     * Test that the snake has the correct initial position.
     */
    @Test
    public void testSnakeInitialPosition() {
        // The snake should start with 3 segments at the center
        assertEquals(3, snake.getBody().size());
        
        // Check that the head is at the expected starting position
        assertEquals(10, snake.getHead().x);
        assertEquals(10, snake.getHead().y);
    }

    /**
     * Test that the snake can move and grow correctly.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Save initial snake body
        int initialSize = snake.getBody().size();
        
        // Move the snake
        snake.move();
        
        // Snake should have moved (head position changed)
        assertNotEquals(10, snake.getHead().x);
        assertNotEquals(10, snake.getHead().y);
        
        // Grow the snake
        snake.grow();
        
        // Snake should have grown
        assertEquals(initialSize + 1, snake.getBody().size());
    }

    /**
     * Test that food generation works correctly.
     */
    @Test
    public void testFoodGeneration() {
        // Generate food on the map
        food.generate(map);
        
        // Food should have a position after generation
        assertNotNull(food.getPosition());
        
        // Position should be within map bounds
        assertTrue(food.getPosition().x >= 0);
        assertTrue(food.getPosition().x < map.getWidth());
        assertTrue(food.getPosition().y >= 0);
        assertTrue(food.getPosition().y < map.getHeight());
    }

    /**
     * Test that the map collision detection works correctly.
     */
    @Test
    public void testMapCollisionDetection() {
        // Create a snake near the edge of the map
        Snake edgeSnake = new Snake();
        
        // Move snake to hit boundary
        // Move left 10 times to reach edge
        for (int i = 0; i < 10; i++) {
            edgeSnake.setDirection(Snake.Direction.LEFT);
            edgeSnake.move();
        }
        
        // Check if collision occurs
        assertTrue(map.checkCollision(edgeSnake));
    }

    /**
     * Test that the score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Initial score should be 0
        assertEquals(0, score.getCurrentScore());
        
        // Update score
        score.update();
        
        // Score should be 10
        assertEquals(10, score.getCurrentScore());
        
        // Update again
        score.update();
        
        // Score should be 20
        assertEquals(20, score.getCurrentScore());
    }
}