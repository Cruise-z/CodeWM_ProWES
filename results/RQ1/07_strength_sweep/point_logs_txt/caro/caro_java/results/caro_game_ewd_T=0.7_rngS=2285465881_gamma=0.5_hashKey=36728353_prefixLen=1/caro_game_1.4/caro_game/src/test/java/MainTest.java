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
        // Test that Main class can be instantiated and run without exceptions
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            throw new RuntimeException("Runtime wiring failed", e);
        }
    }

    /**
     * Tests one small core rule: valid move validation.
     * This test ensures that the Rules class correctly identifies valid moves
     * on an empty board.
     */
    public void testValidMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid on an empty board
        boolean isValid = rules.isValidMove(0, 0);
        if (!isValid) {
            throw new RuntimeException("Expected move at (0, 0) to be valid on empty board");
        }
        
        // Test that a move at position (18, 18) is valid on an empty board
        isValid = rules.isValidMove(18, 18);
        if (!isValid) {
            throw new RuntimeException("Expected move at (18, 18) to be valid on empty board");
        }
        
        // Test that a move outside board boundaries is invalid
        isValid = rules.isValidMove(-1, 0);
        if (isValid) {
            throw new RuntimeException("Expected move at (-1, 0) to be invalid");
        }
        
        isValid = rules.isValidMove(0, 19);
        if (isValid) {
            throw new RuntimeException("Expected move at (0, 19) to be invalid");
        }
    }
}