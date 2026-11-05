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
     * Test that the game can be instantiated and started without errors.
     */
    @Test
    public void testGameInstantiationAndStart() {
        assertNotNull(game);
        // The start method should not throw an exception
        game.start();
    }

    /**
     * Test that the snake can move and grow correctly.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Verify initial state
        assertEquals(3, snake.getBodySize());
        assertEquals(Snake.Direction.RIGHT, snake.getDirection());

        // Move the snake
        snake.move();
        Snake.Position head = snake.getHead();
        assertEquals(11, head.x); // Head should have moved right
        assertEquals(10, head.y);

        // Grow the snake
        snake.grow();
        assertEquals(4, snake.getBodySize());
    }

    /**
     * Test that food generation works correctly.
     */
    @Test
    public void testFoodGeneration() {
        // Generate food initially
        food.generate(map);
        assertNotNull(food.getPosition());
        assertTrue(food.getPosition().x >= 0);
        assertTrue(food.getPosition().y >= 0);
        assertTrue(food.getPosition().x < map.getWidth());
        assertTrue(food.getPosition().y < map.getHeight());
    }

    /**
     * Test that the map correctly detects collisions.
     */
    @Test
    public void testMapCollisionDetection() {
        // Test wall collision - snake at boundary
        snake.setHeadPosition(0, 0); // Set head to corner
        assertTrue(map.checkCollision(snake));

        // Test self collision - create a simple self collision
        snake = new Snake();
        snake.setHeadPosition(10, 10);
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Move up
        snake.move(); // Move up again to make self collision
        assertTrue(map.checkCollision(snake));
    }

    /**
     * Test that the score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        assertEquals(0, score.getCurrentScore());
        score.update();
        assertEquals(10, score.getCurrentScore());
        score.update();
        assertEquals(20, score.getCurrentScore());
    }

    /**
     * Test that the game's update method runs without throwing exceptions.
     */
    @Test
    public void testGameUpdate() {
        // This test verifies the update method doesn't crash
        game.start();
        // Call update once to make sure it works
        game.update();
    }
}