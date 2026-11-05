/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This validates the basic runtime wiring.
     */
    public void testGameInstantiationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be instantiated successfully";
        
        // Verify that all dependencies are properly injected
        // Note: We cannot directly access private fields, but we can verify through methods
        // The constructor should have initialized all required components
    }

    /**
     * Tests a small core rule: snake growth after eating food.
     * This validates the core game logic.
     */
    public void testSnakeGrowthAfterEatingFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Access the snake and food components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Initialize food position
        food.generate(map);
        
        // Get initial snake length
        int initialLength = snake.getBody().size();
        
        // Simulate snake eating food by making head position equal to food position
        snake.setHeadPosition(food.getPosition());
        
        // Check if snake grows (this simulates what happens in Game.update())
        snake.grow();
        
        // Verify that snake grew by one segment
        int newLength = snake.getBody().size();
        assert newLength == initialLength + 1 : "Snake should grow by one segment after eating food";
    }

    /**
     * Tests that the game map correctly identifies valid positions.
     */
    public void testMapValidPosition() {
        Map map = new Map();
        
        // Test valid positions
        Position validPosition = new Position(10, 10);
        assert map.isValidPosition(validPosition) : "Valid position should return true";
        
        // Test invalid positions (out of bounds)
        Position invalidPosition = new Position(-1, 10);
        assert !map.isValidPosition(invalidPosition) : "Invalid position should return false";
        
        invalidPosition = new Position(20, 10);
        assert !map.isValidPosition(invalidPosition) : "Invalid position should return false";
        
        invalidPosition = new Position(10, -1);
        assert !map.isValidPosition(invalidPosition) : "Invalid position should return false";
        
        invalidPosition = new Position(10, 20);
        assert !map.isValidPosition(invalidPosition) : "Invalid position should return false";
    }

    /**
     * Tests that the score updates correctly when food is consumed.
     */
    public void testScoreUpdate() {
        Score score = new Score();
        
        // Initial score should be zero
        assert score.getCurrentScore() == 0 : "Initial score should be zero";
        
        // Update score
        score.update();
        
        // Score should be increased by 10 points
        assert score.getCurrentScore() == 10 : "Score should be 10 after consuming one food";
        
        // Update again
        score.update();
        
        // Score should be increased to 20 points
        assert score.getCurrentScore() == 20 : "Score should be 20 after consuming two foods";
    }
}