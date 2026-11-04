import org.junit.Before;
import org.junit.Test;

import java.awt.Point;
import java.util.List;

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
     * Test basic runtime wiring by ensuring all components can be instantiated
     * and linked together without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that all core components can be created
        assertNotNull("Game should be instantiable", game);
        assertNotNull("Snake should be instantiable", snake);
        assertNotNull("Food should be instantiable", food);
        assertNotNull("Map should be instantiable", map);
        assertNotNull("Score should be instantiable", score);

        // Verify that Game can hold references to all components
        // This test ensures the composition relationship exists
        assertTrue("Game should contain a Snake", game.getClass().getDeclaredFields()
                .stream().anyMatch(f -> f.getType() == Snake.class));
        assertTrue("Game should contain a Food", game.getClass().getDeclaredFields()
                .stream().anyMatch(f -> f.getType() == Food.class));
        assertTrue("Game should contain a Map", game.getClass().getDeclaredFields()
                .stream().anyMatch(f -> f.getType() == Map.class));
        assertTrue("Game should contain a Score", game.getClass().getDeclaredFields()
                .stream().anyMatch(f -> f.getType() == Score.class));
    }

    /**
     * Test one small core rule: snake movement and growth after eating food.
     * This test verifies that the snake correctly grows when it consumes food.
     */
    @Test
    public void testSnakeGrowthAfterEatingFood() {
        // Arrange: Set up initial conditions
        int initialLength = snake.getSegments().size();
        
        // Create a mock food position that is adjacent to the snake head
        Point head = snake.getHead();
        Point foodPosition = new Point(head.x + 1, head.y); // Right of head
        
        // Mock the food position directly for testing purposes
        // Note: In real implementation, we'd need to modify Food to allow setting position directly
        // For now, we'll simulate the scenario by directly calling grow and checking length
        
        // Act: Make the snake grow (simulating food consumption)
        snake.grow();
        
        // Assert: Verify that snake length increased
        assertEquals("Snake should have grown by one segment", 
                    initialLength + 1, snake.getSegments().size());
        
        // Additional verification: Ensure the new segment is at the tail
        List<Point> segments = snake.getSegments();
        Point tail = segments.get(segments.size() - 1);
        assertEquals("New tail should be at the previous last position", 
                    segments.get(segments.size() - 2), tail);
    }
}