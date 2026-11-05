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
        // Test that the main class can be instantiated and run without exceptions
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            throw new RuntimeException("Runtime wiring failed: " + e.getMessage(), e);
        }
    }

    /**
     * Tests one small core rule: valid move validation.
     * Ensures that the rules engine correctly identifies valid moves.
     */
    public void testValidMoveValidation() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test valid move within board boundaries
        boolean result = rules.isValidMove(9, 9);
        if (!result) {
            throw new RuntimeException("Valid move at (9,9) was rejected");
        }
        
        // Test invalid move outside board boundaries
        result = rules.isValidMove(-1, 5);
        if (result) {
            throw new RuntimeException("Invalid move at (-1,5) was accepted");
        }
        
        // Test invalid move on occupied position
        // First place a piece
        rules.placePiece(1, 5, 5);
        result = rules.isValidMove(5, 5);
        if (result) {
            throw new RuntimeException("Move at occupied position (5,5) was accepted");
        }
    }
}