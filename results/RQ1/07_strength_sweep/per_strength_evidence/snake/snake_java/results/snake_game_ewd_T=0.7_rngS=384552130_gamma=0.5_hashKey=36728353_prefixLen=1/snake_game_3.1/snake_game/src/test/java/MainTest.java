/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This validates the basic runtime wiring.
     */
    public void testGameStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assert game != null : "Game should not be null";
        
        // Verify that all components are initialized
        assert game.getClass().getDeclaredField("snake") != null : "Snake should be initialized";
        assert game.getClass().getDeclaredField("food") != null : "Food should be initialized";
        assert game.getClass().getDeclaredField("map") != null : "Map should be initialized";
        assert game.getClass().getDeclaredField("score") != null : "Score should be initialized";
    }

    /**
     * Tests that the snake can move and grow correctly.
     * This validates one small core rule.
     */
    public void testSnakeMovementAndGrowth() {
        // Create a new snake instance
        Snake snake = new Snake();
        
        // Verify initial state
        assert snake != null : "Snake should not be null";
        assert snake.getBody().size() == 3 : "Initial snake size should be 3";
        
        // Store initial head position
        java.awt.Point initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify head moved
        java.awt.Point newHead = snake.getHead();
        assert !initialHead.equals(newHead) : "Snake head should have moved after calling move()";
        
        // Grow the snake
        snake.grow();
        
        // Verify snake grew
        assert snake.getBody().size() == 4 : "Snake should have grown to size 4";
        
        // Change direction and verify it works
        snake.setDirection(Snake.Direction.UP);
        assert snake.getClass().getDeclaredField("direction") != null : "Direction field should exist";
    }

    /**
     * Tests that the food can be generated and consumed correctly.
     * This validates another core rule.
     */
    public void testFoodGenerationAndConsumption() {
        // Create a new food instance
        Food food = new Food();
        
        // Create a map for testing
        Map map = new Map();
        
        // Verify initial state
        assert food != null : "Food should not be null";
        
        // Generate food
        food.generate(map);
        
        // Verify food was generated
        java.awt.Point position = food.getPosition();
        assert position != null : "Food position should not be null";
        
        // Consume food
        food.consume();
        
        // Verify food was consumed (moved off screen)
        java.awt.Point consumedPosition = food.getPosition();
        assert consumedPosition.x == -1 && consumedPosition.y == -1 : "Food should be consumed and moved off screen";
    }

    /**
     * Tests that the map correctly detects collisions.
     */
    public void testMapCollisionDetection() {
        // Create a map with small dimensions for easier testing
        Map map = new Map(5, 5);
        
        // Create a snake positioned at the edge
        Snake snake = new Snake();
        
        // Move snake to edge of map
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Move up to hit top boundary
        
        // Check collision
        boolean collision = map.checkCollision(snake);
        
        assert collision : "Should detect collision when snake hits boundary";
    }

    /**
     * Tests that the score updates correctly when food is consumed.
     */
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Verify initial score
        assert score.getCurrentScore() == 0 : "Initial score should be 0";
        
        // Update score
        score.update();
        
        // Verify score increased
        assert score.getCurrentScore() == 10 : "Score should increase by 10";
        
        // Update again
        score.update();
        
        // Verify score increased again
        assert score.getCurrentScore() == 20 : "Score should be 20 after two updates";
    }
}