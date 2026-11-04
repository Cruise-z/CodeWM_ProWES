/**
 * Test class for the Caro game protocol.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {
    
    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    public void testRuntimeWiring() {
        // Test that Main class can be instantiated and run without throwing exceptions
        try {
            Main main = new Main();
            // Since startGame() is void, we just ensure it doesn't throw
            main.game = new Game();
            main.game.startGame();
        } catch (Exception e) {
            throw new RuntimeException("Runtime wiring test failed", e);
        }
    }
    
    /**
     * Tests one small core rule: valid move validation in the Rules class.
     * This ensures that the game rules are correctly implemented for basic functionality.
     */
    public void testCoreRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid move at position (0,0)
        boolean validMove = rules.isValidMove(0, 0);
        if (!validMove) {
            throw new RuntimeException("Valid move at (0,0) should be accepted");
        }
        
        // Test invalid move at position (-1,-1) - out of bounds
        boolean invalidMove = rules.isValidMove(-1, -1);
        if (invalidMove) {
            throw new RuntimeException("Invalid move at (-1,-1) should be rejected");
        }
        
        // Test invalid move at position (15,15) - out of bounds
        invalidMove = rules.isValidMove(15, 15);
        if (invalidMove) {
            throw new RuntimeException("Invalid move at (15,15) should be rejected");
        }
        
        // Test invalid move at already occupied position (0,0) after making a move
        rules.makeMove(0, 0, 'X');
        boolean occupiedMove = rules.isValidMove(0, 0);
        if (occupiedMove) {
            throw new RuntimeException("Move at already occupied position (0,0) should be rejected");
        }
    }
}