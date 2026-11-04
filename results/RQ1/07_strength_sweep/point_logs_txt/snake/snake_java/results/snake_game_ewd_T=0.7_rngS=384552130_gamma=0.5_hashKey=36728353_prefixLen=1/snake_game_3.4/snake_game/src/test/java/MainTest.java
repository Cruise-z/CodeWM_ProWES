import org.junit.Before;
import org.junit.Test;

import java.awt.Point;
import java.util.List;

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
     * Sets up the test environment before each test method.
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
     * Tests that the main class can be instantiated and started without errors.
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testMainClassInstantiation() {
        assertNotNull("Game should be instantiated successfully", game);
        assertNotNull("Snake should be instantiated successfully", snake);
        assertNotNull("Food should be instantiated successfully", food);
        assertNotNull("Map should be instantiated successfully", map);
        assertNotNull("Score should be instantiated successfully", score);
    }

    /**
     * Tests that the snake can move and grow properly.
     * This validates one small core rule related to snake behavior.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Initial state
        List<Point> originalBody = snake.getBody();
        assertEquals("Initial snake body should have 3 segments", 3, originalBody.size());

        // Move snake
        snake.move();
        List<Point> afterMoveBody = snake.getBody();
        assertEquals("After moving, snake body should still have 3 segments", 3, afterMoveBody.size());

        // Check head position after move
        Point headAfterMove = snake.getHead();
        assertNotNull("Head should not be null after move", headAfterMove);
        
        // Verify head moved right (initial direction is RIGHT)
        Point initialHead = originalBody.get(0);
        assertEquals("Head should have moved right", initialHead.x + 1, headAfterMove.x);
        assertEquals("Head should remain at same Y coordinate", initialHead.y, headAfterMove.y);

        // Grow snake
        snake.grow();
        List<Point> afterGrowBody = snake.getBody();
        assertEquals("After growing, snake body should have 4 segments", 4, afterGrowBody.size());

        // Check that the last segment is duplicated (as per grow implementation)
        Point tail = afterGrowBody.get(afterGrowBody.size() - 1);
        Point secondLast = afterGrowBody.get(afterGrowBody.size() - 2);
        assertEquals("Last segment should be same as second last after grow", tail, secondLast);
    }

    /**
     * Tests that food generation works correctly and respects map boundaries.
     */
    @Test
    public void testFoodGeneration() {
        // Generate food on a default map
        food.generate(map);
        Point foodPosition = food.getPosition();
        
        assertNotNull("Food position should not be null after generation", foodPosition);
        
        // Check that food is within map boundaries
        assertTrue("Food X coordinate should be within map width", 
                   foodPosition.x >= 0 && foodPosition.x < map.getWidth());
        assertTrue("Food Y coordinate should be within map height", 
                   foodPosition.y >= 0 && foodPosition.y < map.getHeight());
    }

    /**
     * Tests that the map correctly detects collisions with boundaries.
     */
    @Test
    public void testMapBoundaryCollisionDetection() {
        // Create a snake positioned at the edge of the map
        Snake edgeSnake = new Snake();
        
        // Move snake to hit left boundary
        edgeSnake.setDirection(Snake.Direction.LEFT);
        edgeSnake.move(); // Move to hit boundary
        
        // Check collision
        boolean collision = map.checkCollision(edgeSnake);
        assertTrue("Snake should collide with left boundary", collision);
    }

    /**
     * Tests that the score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        int initialScore = score.getCurrentScore();
        assertEquals("Initial score should be zero", 0, initialScore);
        
        // Update score (simulate eating food)
        score.update();
        int scoreAfterUpdate = score.getCurrentScore();
        assertEquals("Score should increase by 10", 10, scoreAfterUpdate);
        
        // Update again
        score.update();
        int scoreAfterSecondUpdate = score.getCurrentScore();
        assertEquals("Score should increase by another 10", 20, scoreAfterSecondUpdate);
    }
}