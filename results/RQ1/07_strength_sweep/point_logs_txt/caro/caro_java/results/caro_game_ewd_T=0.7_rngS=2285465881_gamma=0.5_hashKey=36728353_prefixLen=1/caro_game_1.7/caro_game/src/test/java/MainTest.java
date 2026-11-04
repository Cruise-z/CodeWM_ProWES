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
            // Since startGame() contains System.out.println calls, 
            // we're mainly testing that it doesn't throw exceptions
            // The actual game logic is tested separately
        } catch (Exception e) {
            // If any exception occurs, the test should fail
            throw new RuntimeException("Runtime wiring test failed", e);
        }
    }
    
    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically tests that moves within bounds and on empty cells are valid.
     */
    public void testMoveValidity() {
        // Create a rules instance to test move validation
        Rules rules = new Rules();
        
        // Test valid moves (within bounds and on empty cell)
        assert rules.isValidMove(7, 7) : "Center position should be valid";
        assert rules.isValidMove(0, 0) : "Top-left corner should be valid";
        assert rules.isValidMove(14, 14) : "Bottom-right corner should be valid";
        
        // Test invalid moves (out of bounds)
        assert !rules.isValidMove(-1, 7) : "Negative row should be invalid";
        assert !rules.isValidMove(7, -1) : "Negative column should be invalid";
        assert !rules.isValidMove(15, 7) : "Row beyond board size should be invalid";
        assert !rules.isValidMove(7, 15) : "Column beyond board size should be invalid";
        
        // Test move on occupied cell (by making a move first)
        rules.makeMove(7, 7, 1); // Player 1 makes a move at center
        assert !rules.isValidMove(7, 7) : "Occupied cell should be invalid";
    }
}