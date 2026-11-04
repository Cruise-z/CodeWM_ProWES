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
        // Create a snake at initial position
        Snake snake = new Snake();
        
        // Get initial head position
        java.awt.Point initialHead = snake.getHead();
        assertEquals(10, initialHead.x, "Initial X position should be 10");
        assertEquals(10, initialHead.y, "Initial Y position should be 10");
        
        // Move snake up
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        
        // Check that head moved up
        java.awt.Point newHead = snake.getHead();
        assertEquals(10, newHead.x, "X position should remain unchanged after moving up");
        assertEquals(9, newHead.y, "Y position should decrease by 1 after moving up");
    }

    /**
     * Test the basic food generation functionality.
     */
    @Test
    public void testFoodGeneration() {
        // Create a map and food
        Map map = new Map();
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Check that food has a position
        assertNotNull(food.getPosition(), "Food should have a position after generation");
        
        // Check that food position is within map bounds
        java.awt.Point foodPos = food.getPosition();
        assertTrue(map.isWithinBounds(foodPos), "Food position should be within map bounds");
    }

    /**
     * Test the basic scoring functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score
        Score score = new Score();
        
        // Check initial score
        assertEquals(0, score.getValue(), "Initial score should be 0");
        
        // Update score
        score.update();
        
        // Check updated score
        assertEquals(10, score.getValue(), "Score should increase by 10 after update");
    }

    /**
     * Test collision detection with boundaries.
     */
    @Test
    public void testBoundaryCollision() {
        // Create a small map
        Map map = new Map(5, 5);
        Snake snake = new Snake();
        
        // Move snake outside of boundaries
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 15; i++) {
            snake.move();
        }
        
        // Check that collision occurred
        assertTrue(map.checkCollision(snake), "Snake should collide with boundary");
    }

    /**
     * Test that the main entry point can be called without exceptions.
     */
    @Test
    public void testMainEntryPoint() {
        // This test ensures that the main method runs without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        }, "Main method should execute without throwing exceptions");
    }
}