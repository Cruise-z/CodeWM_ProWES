/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Start the game - this should not throw any exceptions
        game.start();
    }

    /**
     * Tests the core rule: snake grows when it eats food.
     */
    public void testSnakeGrowthOnFoodConsumption() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the initial snake body size
        int initialSize = game.getSnake().getBody().size();
        
        // Manually set food position to match snake head to trigger consumption
        // We need to access the internal state directly for this test
        game.getFood().setPosition(game.getSnake().getHead());
        
        // Perform one game update cycle
        game.update();
        
        // After consuming food, snake should have grown
        int newSize = game.getSnake().getBody().size();
        
        // Verify that snake grew by one segment
        assert newSize == initialSize + 1 : "Snake should have grown by one segment after eating food";
    }
}