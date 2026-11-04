import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    private Game game;
    private Snake snake;
    private Food food;
    private Map map;
    private Score score;

    /**
     * Set up test fixtures before each test method.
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
        assertNotNull("Game should be instantiated successfully", game);
    }

    /**
     * Test that the snake can be instantiated without errors.
     */
    @Test
    public void testSnakeInstantiation() {
        assertNotNull("Snake should be instantiated successfully", snake);
    }

    /**
     * Test that the food can be instantiated without errors.
     */
    @Test
    public void testFoodInstantiation() {
        assertNotNull("Food should be instantiated successfully", food);
    }

    /**
     * Test that the map can be instantiated without errors.
     */
    @Test
    public void testMapInstantiation() {
        assertNotNull("Map should be instantiated successfully", map);
    }

    /**
     * Test that the score can be instantiated without errors.
     */
    @Test
    public void testScoreInstantiation() {
        assertNotNull("Score should be instantiated successfully", score);
    }

    /**
     * Test basic functionality of snake movement.
     * Verify that snake can move and change direction properly.
     */
    @Test
    public void testSnakeMovementAndDirection() {
        // Initial direction should be UP
        assertEquals("Initial snake direction should be UP", Snake.Direction.UP, snake.getDirection());

        // Change direction to DOWN
        snake.setDirection(Snake.Direction.DOWN);
        assertEquals("Snake direction should be changed to DOWN", Snake.Direction.DOWN, snake.getDirection());

        // Move the snake
        snake.move();

        // Check that snake has moved
        assertTrue("Snake head should have moved", snake.getHead().y > 10);
    }

    /**
     * Test that food can be generated at a valid position.
     */
    @Test
    public void testFoodGeneration() {
        // Generate food on a map
        food.generate(map);

        // Check that food has a valid position
        assertNotNull("Food position should not be null after generation", food.getPosition());
        assertTrue("Food X coordinate should be within map bounds", 
                   food.getPosition().x >= 0 && food.getPosition().x < map.getWidth());
        assertTrue("Food Y coordinate should be within map bounds", 
                   food.getPosition().y >= 0 && food.getPosition().y < map.getHeight());
    }

    /**
     * Test that map collision detection works correctly.
     */
    @Test
    public void testMapCollisionDetection() {
        // Create a snake at the edge of the map
        Snake edgeSnake = new Snake();
        // Move snake to edge of map
        edgeSnake.setDirection(Snake.Direction.LEFT); // Move left from starting position
        edgeSnake.move(); // Move to edge
        
        // Check for collision
        boolean collision = map.checkCollision(edgeSnake);
        
        assertTrue("Snake at map boundary should trigger collision", collision);
    }

    /**
     * Test that score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Initial score should be 0
        assertEquals("Initial score should be 0", 0, score.getCurrentScore());

        // Update score
        score.update();
        
        // Check that score increased
        assertEquals("Score should increase by 10", 10, score.getCurrentScore());
    }
}