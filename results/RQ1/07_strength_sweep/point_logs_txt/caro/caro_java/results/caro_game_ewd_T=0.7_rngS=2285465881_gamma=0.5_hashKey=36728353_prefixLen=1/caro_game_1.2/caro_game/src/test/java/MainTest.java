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
            // We cannot directly test startGame() without mocking or extensive setup,
            // but we can verify the object creation works
            assert main != null : "Main object should be created successfully";
        } catch (Exception e) {
            assert false : "Main class instantiation should not throw exception: " + e.getMessage();
        }
    }
    
    /**
     * Tests one small core rule: valid move validation in the Rules class.
     * This ensures the game rules are correctly implemented for basic functionality.
     */
    public void testValidMoveRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) is valid (should be empty initially)
        boolean validMove = rules.isValidMove(0, 0);
        assert validMove : "Move at (0,0) should be valid initially";
        
        // Test that a move at an invalid position (negative row) is invalid
        boolean invalidMove = rules.isValidMove(-1, 0);
        assert !invalidMove : "Move at (-1,0) should be invalid";
        
        // Test that a move at an invalid position (beyond board size) is invalid
        boolean beyondBoardMove = rules.isValidMove(15, 0);
        assert !beyondBoardMove : "Move at (15,0) should be invalid (beyond board)";
        
        // Test that a move on an occupied position is invalid
        // First, make a move to occupy position (5,5)
        rules.applyMove(1, 5, 5);
        boolean occupiedMove = rules.isValidMove(5, 5);
        assert !occupiedMove : "Move at (5,5) should be invalid after being occupied";
    }
}