/**
 * Test class for the Main class to verify basic runtime wiring
 * and a small core logic check.
 */
public class MainTest {

    /**
     * Tests that the Main class can be instantiated and started without errors.
     * This verifies basic runtime wiring.
     */
    public void testMainInstantiationAndStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assert main.game != null : "Game should be initialized";
        
        // Verify that the game is of the correct type
        assert main.game instanceof Game : "Game field should be an instance of Game";
    }

    /**
     * Tests a small core logic check in the Game class.
     * Specifically, verifies that bricks are initialized correctly.
     */
    public void testGameBrickInitialization() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that bricks array is properly initialized
        assert game.bricks != null : "Bricks array should not be null";
        
        // Verify that the number of bricks matches expected count
        assert game.bricks.length == 50 : "Should have 50 bricks (5 rows * 10 columns)";
        
        // Verify that all bricks are properly initialized
        for (int i = 0; i < game.bricks.length; i++) {
            assert game.bricks[i] != null : "All bricks should be initialized";
        }
    }
}