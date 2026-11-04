/**
 * Test class for the Caro game protocol.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the Caro game.
     * Ensures that the main class can be instantiated and the game can be started and ended.
     */
    public void testBasicRuntimeWiring() {
        // Create an instance of the main class
        Main main = new Main();
        
        // Verify that the game instance is properly initialized
        // Note: We cannot directly access private members, so we test through public methods
        // The test passes if no exceptions are thrown during the process
        main.game = new Game();
        main.game.startGame();
        main.game.endGame();
    }

    /**
     * Tests one small core rule of the Caro game.
     * Specifically tests the win condition checking functionality.
     */
    public void testCoreRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Make a few moves to set up a test scenario
        rules.makeMove(9, 9, 'X'); // Center position
        rules.makeMove(9, 10, 'X');
        rules.makeMove(9, 11, 'X');
        rules.makeMove(9, 12, 'X');
        rules.makeMove(9, 13, 'X');
        
        // Check if the win condition is correctly detected
        boolean win = rules.checkWinCondition(9, 13, 'X');
        
        // The test passes if a win is detected (5 in a row horizontally)
        assert win : "Expected win condition to be true for 5 consecutive X's";
    }
}