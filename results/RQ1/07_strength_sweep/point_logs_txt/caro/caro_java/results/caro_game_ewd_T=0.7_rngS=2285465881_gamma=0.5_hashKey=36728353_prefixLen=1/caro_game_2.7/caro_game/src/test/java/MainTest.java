/**
 * Test class for the Caro game protocol.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    public void testBasicRuntimeWiring() {
        // Create an instance of the main class
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        // Note: We cannot directly access private fields, but we can verify behavior
        // The test passes if no exception is thrown when starting the game
        try {
            // This should not throw any exceptions
            main.game = new Game();
            main.game.startGame();
            
            // If we reach here, the basic wiring works
        } catch (Exception e) {
            // Fail the test if any exception occurs
            throw new RuntimeException("Basic runtime wiring failed", e);
        }
    }

    /**
     * Tests one small core rule: valid move validation in the Rules class.
     * Specifically tests that a move is valid when it's within bounds,
     * on an empty cell, and uses a valid player symbol.
     */
    public void testValidMoveRule() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test case 1: Valid move in the center of the board
        boolean result1 = rules.isValidMove(9, 9, 'X');
        if (!result1) {
            throw new RuntimeException("Valid move at center failed");
        }
        
        // Test case 2: Valid move on edge of the board
        boolean result2 = rules.isValidMove(0, 0, 'O');
        if (!result2) {
            throw new RuntimeException("Valid move on edge failed");
        }
        
        // Test case 3: Invalid move - out of bounds
        boolean result3 = rules.isValidMove(-1, 5, 'X');
        if (result3) {
            throw new RuntimeException("Invalid move (negative row) incorrectly accepted");
        }
        
        // Test case 4: Invalid move - occupied cell
        rules.placeSymbol(5, 5, 'X');
        boolean result4 = rules.isValidMove(5, 5, 'O');
        if (result4) {
            throw new RuntimeException("Invalid move (occupied cell) incorrectly accepted");
        }
        
        // Test case 5: Invalid move - invalid player symbol
        boolean result5 = rules.isValidMove(10, 10, 'Z');
        if (result5) {
            throw new RuntimeException("Invalid move (invalid symbol) incorrectly accepted");
        }
        
        // All tests passed
    }
}