/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Start the game - should not throw any exceptions
        game.start();
    }

    /**
     * Tests that the snake can move and grow correctly.
     */
    public void testSnakeMovementAndGrowth() {
        // Create a new snake instance
        Snake snake = new Snake();
        
        // Store the initial length
        int initialLength = snake.getBody().size();
        
        // Move the snake
        snake.move();
        
        // Check that the snake moved (head position changed)
        // We don't check exact position since that depends on direction
        // but we know the body should have shifted
        assert(snake.getBody().size() == initialLength);
        
        // Grow the snake
        snake.grow();
        
        // Check that the snake grew by one segment
        assert(snake.getBody().size() == initialLength + 1);
    }

    /**
     * Tests that food generation works correctly.
     */
    public void testFoodGeneration() {
        // Create a new food instance
        Food food = new Food();
        
        // Create a map for food generation
        Map map = new Map();
        
        // Generate new food position
        food.generate(map);
        
        // Check that food has a valid position (within map bounds)
        java.awt.Point position = food.getPosition();
        assert(position.x >= 0 && position.x < map.getWidth());
        assert(position.y >= 0 && position.y < map.getHeight());
    }

    /**
     * Tests that the map collision detection works correctly.
     */
    public void testMapCollisionDetection() {
        // Create a new map instance
        Map map = new Map();
        
        // Create a snake instance
        Snake snake = new Snake();
        
        // Check collision when snake is within bounds and not colliding with itself
        boolean collision = map.checkCollision(snake);
        assert(!collision);
    }

    /**
     * Tests that the scoring system works correctly.
     */
    public void testScoreUpdate() {
        // Create a new score instance
        Score score = new Score();
        
        // Store the initial score
        int initialScore = score.getCurrentScore();
        
        // Update the score
        score.update();
        
        // Check that the score increased by the correct amount
        assert(score.getCurrentScore() == initialScore + 10);
    }
}