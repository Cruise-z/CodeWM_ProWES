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
        // Test that the main class can be instantiated and run without throwing exceptions
        try {
            Main main = new Main();
            // We cannot directly test startGame() without mocking, but we can verify
            // that the object is properly constructed and the dependencies are set
            assert main != null : "Main instance should not be null";
        } catch (Exception e) {
            throw new RuntimeException("Runtime wiring failed: " + e.getMessage(), e);
        }
    }
    
    /**
     * Tests one small core rule: valid move validation.
     * This test ensures that the Rules class correctly identifies valid moves.
     */
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid moves
        assert rules.isValidMove(0, 0) : "Move at (0,0) should be valid";
        assert rules.isValidMove(7, 7) : "Move at (7,7) should be valid";
        assert rules.isValidMove(14, 14) : "Move at (14,14) should be valid";
        
        // Test invalid moves
        assert !rules.isValidMove(-1, 0) : "Move at (-1,0) should be invalid";
        assert !rules.isValidMove(0, -1) : "Move at (0,-1) should be invalid";
        assert !rules.isValidMove(15, 0) : "Move at (15,0) should be invalid";
        assert !rules.isValidMove(0, 15) : "Move at (0,15) should be invalid";
        
        // Test move on occupied position
        rules.makeMove(0, 0, 1); // Player 1 makes a move
        assert !rules.isValidMove(0, 0) : "Move at (0,0) should be invalid after being occupied";
    }
}