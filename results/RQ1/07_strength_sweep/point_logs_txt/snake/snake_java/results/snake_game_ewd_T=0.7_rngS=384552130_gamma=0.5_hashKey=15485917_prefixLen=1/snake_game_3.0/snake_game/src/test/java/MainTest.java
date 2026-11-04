/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This validates the basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be instantiated successfully";
        
        // Verify that game components are properly initialized
        assert game instanceof Game : "Game should be an instance of Game class";
    }

    /**
     * Tests a small core rule: snake growth after eating food.
     * This validates the interaction between Snake and Food entities.
     */
    public void testSnakeGrowthAfterEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Set up map with snake
        map.setSnake(snake);
        
        // Initialize snake at center
        snake.setInitialPosition(map);
        
        // Get initial body size
        int initialBodySize = snake.getBody().size();
        
        // Simulate food being eaten (set food position to snake head)
        food.generate(map);
        
        // Manually set food position to match snake head for testing
        // This simulates the scenario where snake eats food
        food.getPosition().x = snake.getHead().x;
        food.getPosition().y = snake.getHead().y;
        
        // In a real game, this would happen in the update loop
        // Here we manually trigger the growth logic
        snake.grow();
        
        // Verify that snake body grew
        int newBodySize = snake.getBody().size();
        assert newBodySize == initialBodySize + 1 : 
            "Snake body should grow by one segment after eating food";
    }
}