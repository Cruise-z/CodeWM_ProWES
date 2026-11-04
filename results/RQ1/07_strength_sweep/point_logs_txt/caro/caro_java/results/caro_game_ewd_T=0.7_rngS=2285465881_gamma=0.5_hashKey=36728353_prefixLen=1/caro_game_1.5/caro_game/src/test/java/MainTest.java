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
        // Test that the main class can be instantiated and run without exceptions
        try {
            Main main = new Main();
            // Since startGame() prints to console, we just verify it doesn't throw
            main.game = new Game();
            main.game.startGame();
        } catch (Exception e) {
            throw new RuntimeException("Runtime wiring test failed", e);
        }
    }
    
    /**
     * Tests one small core rule: the validity of a move on the board.
     * This test ensures that the rules engine correctly identifies valid moves.
     */
    public void testMoveValidity() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) - should be valid since board is empty
        boolean isValid = rules.isValidMove(0, 0);
        if (!isValid) {
            throw new RuntimeException("Valid move at (0, 0) was incorrectly marked as invalid");
        }
        
        // Test an invalid move at position (20, 20) - out of bounds
        isValid = rules.isValidMove(20, 20);
        if (isValid) {
            throw new RuntimeException("Invalid move at (20, 20) was incorrectly marked as valid");
        }
        
        // Test an invalid move at position (-1, 0) - negative index
        isValid = rules.isValidMove(-1, 0);
        if (isValid) {
            throw new RuntimeException("Invalid move at (-1, 0) was incorrectly marked as valid");
        }
        
        // Test an invalid move at position (0, 0) again after placing a stone
        // First place a stone at (0, 0)
        rules.checkWinCondition(0, 0, 1); // This will update the board
        // Now try to place another stone at the same position
        isValid = rules.isValidMove(0, 0);
        if (isValid) {
            throw new RuntimeException("Move at occupied position (0, 0) was incorrectly marked as valid");
        }
    }
}