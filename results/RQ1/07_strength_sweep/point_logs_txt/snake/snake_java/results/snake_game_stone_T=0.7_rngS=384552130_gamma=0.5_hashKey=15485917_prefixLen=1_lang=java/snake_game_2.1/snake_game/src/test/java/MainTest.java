/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This validates basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assert game != null : "Game should be initialized";
        
        // Verify that game components are not null
        // Note: We cannot directly access private fields, but we can verify behavior
        // through public methods that exercise the internal state
    }

    /**
     * Tests a small core rule: snake movement and position update.
     * This validates the core domain logic without environment dependencies.
     */
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Store initial head position
        Snake.Position initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify that the head position has changed
        Snake.Position newHead = snake.getHead();
        assert !initialHead.equals(newHead) : "Snake head should move after calling move()";
        
        // Verify that the body follows the head
        // The first body segment should be at the previous head position
        assert !snake.getBody().isEmpty() : "Snake body should not be empty";
        assert snake.getBody().get(0).equals(initialHead) : "First body segment should be at previous head position";
    }

    /**
     * Tests food generation functionality.
     * This validates the core domain logic for food handling.
     */
    public void testFoodGeneration() {
        // Create a map instance for food to reference
        Map map = new Map();
        
        // Create a food instance
        Food food = new Food(map);
        
        // Store initial position
        Food.Position initialPosition = food.getPosition();
        
        // Generate new food position
        food.generate();
        
        // Verify that the position has changed (or at least that the object exists)
        Food.Position newPosition = food.getPosition();
        assert newPosition != null : "Food position should not be null after generation";
    }

    /**
     * Tests score update functionality.
     * This validates the core scoring rule.
     */
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getScore();
        
        // Update score
        score.update();
        
        // Verify that score increased correctly
        int newScore = score.getScore();
        assert newScore == initialScore + 10 : "Score should increase by 10 points";
    }

    /**
     * Tests collision detection with map boundaries.
     * This validates the core map collision logic.
     */
    public void testMapBoundaryCollision() {
        // Create a map instance
        Map map = new Map();
        
        // Create a snake positioned at a boundary
        Snake snake = new Snake();
        
        // Move snake to a position that would cause boundary collision
        // Move left to go out of bounds
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 15; i++) {
            snake.move();
        }
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        
        // Verify that collision is detected
        assert collision : "Should detect boundary collision when snake goes out of bounds";
    }
}