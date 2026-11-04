import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /** Game instance for testing */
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
        assertNotNull("Game should not be null after instantiation", game);
    }

    /**
     * Tests that the snake is properly initialized within the game.
     */
    @Test
    public void testSnakeInitialization() {
        // Accessing private field through reflection for testing purposes
        // This is acceptable for a protocol-level test
        try {
            java.lang.reflect.Field snakeField = Game.class.getDeclaredField("snake");
            snakeField.setAccessible(true);
            Snake snake = (Snake) snakeField.get(game);
            assertNotNull("Snake should not be null after game initialization", snake);
        } catch (Exception e) {
            fail("Failed to access snake field: " + e.getMessage());
        }
    }

    /**
     * Tests that the food is properly initialized within the game.
     */
    @Test
    public void testFoodInitialization() {
        try {
            java.lang.reflect.Field foodField = Game.class.getDeclaredField("food");
            foodField.setAccessible(true);
            Food food = (Food) foodField.get(game);
            assertNotNull("Food should not be null after game initialization", food);
        } catch (Exception e) {
            fail("Failed to access food field: " + e.getMessage());
        }
    }

    /**
     * Tests that the map is properly initialized within the game.
     */
    @Test
    public void testMapInitialization() {
        try {
            java.lang.reflect.Field mapField = Game.class.getDeclaredField("map");
            mapField.setAccessible(true);
            Map map = (Map) mapField.get(game);
            assertNotNull("Map should not be null after game initialization", map);
        } catch (Exception e) {
            fail("Failed to access map field: " + e.getMessage());
        }
    }

    /**
     * Tests that the score is properly initialized within the game.
     */
    @Test
    public void testScoreInitialization() {
        try {
            java.lang.reflect.Field scoreField = Game.class.getDeclaredField("score");
            scoreField.setAccessible(true);
            Score score = (Score) scoreField.get(game);
            assertNotNull("Score should not be null after game initialization", score);
        } catch (Exception e) {
            fail("Failed to access score field: " + e.getMessage());
        }
    }

    /**
     * Tests one small core rule: snake movement does not cause immediate collision
     * when starting at initial position.
     */
    @Test
    public void testSnakeMovementDoesNotImmediateCollision() {
        // Access snake directly for testing
        Snake snake = new Snake();
        Point originalHead = snake.getHead();
        
        // Move snake
        snake.move();
        Point newHead = snake.getHead();
        
        // Verify head moved correctly (simple directional check)
        assertEquals("Snake head should move in current direction", 
                     originalHead.x + 1, newHead.x); // Moving right by default
        assertEquals("Snake head should move in current direction", 
                     originalHead.y, newHead.y);
        
        // Verify no self-collision immediately after move
        assertFalse("Snake should not collide with itself immediately after moving",
                   snake.hasCollidedWithSelf());
    }
}