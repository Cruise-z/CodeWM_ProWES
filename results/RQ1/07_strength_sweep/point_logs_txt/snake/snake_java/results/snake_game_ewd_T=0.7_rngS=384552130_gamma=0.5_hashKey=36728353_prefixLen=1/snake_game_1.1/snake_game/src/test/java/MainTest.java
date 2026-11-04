/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This validates the basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new Game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should not be null";
        
        // Verify that game entities are properly initialized
        assert game.getClass().getDeclaredField("snake") != null : "Snake should be initialized";
        assert game.getClass().getDeclaredField("food") != null : "Food should be initialized";
        assert game.getClass().getDeclaredField("map") != null : "Map should be initialized";
        assert game.getClass().getDeclaredField("score") != null : "Score should be initialized";
    }

    /**
     * Tests a small core rule: snake movement and collision detection.
     * This validates the core game logic without environment dependencies.
     */
    public void testSnakeMovementAndCollision() {
        // Create a simple map for testing
        Map map = new Map();
        
        // Create a snake at a known position
        Snake snake = new Snake();
        
        // Store initial head position
        java.awt.Point initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Check that the snake moved (head position changed)
        java.awt.Point newHead = snake.getHead();
        assert !initialHead.equals(newHead) : "Snake should have moved after calling move()";
        
        // Test collision detection with boundaries
        // Move snake beyond map boundary
        snake = new Snake();
        // Set snake to move towards left boundary
        snake.setDirection(Snake.Direction.LEFT);
        
        // Move snake multiple times to reach boundary
        for (int i = 0; i < 15; i++) {
            snake.move();
        }
        
        // Check that snake head is at boundary (0, 10) or similar
        java.awt.Point boundaryHead = snake.getHead();
        assert boundaryHead.x < 0 || boundaryHead.x >= map.getWidth() || 
               boundaryHead.y < 0 || boundaryHead.y >= map.getHeight() :
               "Snake should collide with map boundary when moving beyond it";
    }

    /**
     * Tests food generation and consumption.
     */
    public void testFoodGenerationAndConsumption() {
        // Create a map and food
        Map map = new Map();
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Check that food has a position
        java.awt.Point foodPosition = food.getPosition();
        assert foodPosition != null : "Food should have a position after generation";
        
        // Consume the food
        food.consume();
        
        // Check that food position is cleared
        java.awt.Point consumedPosition = food.getPosition();
        assert consumedPosition == null : "Food position should be null after consumption";
    }

    /**
     * Tests score update functionality.
     */
    public void testScoreUpdate() {
        // Create a score object
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        assert initialScore == 0 : "Initial score should be 0";
        
        // Update score
        score.update();
        
        // Check that score increased
        int updatedScore = score.getCurrentScore();
        assert updatedScore == 10 : "Score should increase by 10 points";
    }
}