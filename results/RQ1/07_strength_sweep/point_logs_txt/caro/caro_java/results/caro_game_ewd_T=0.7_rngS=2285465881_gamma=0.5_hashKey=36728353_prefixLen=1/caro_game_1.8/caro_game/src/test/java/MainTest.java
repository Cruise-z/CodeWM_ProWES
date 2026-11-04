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
            Main.main(new String[]{});
        } catch (Exception e) {
            throw new RuntimeException("Runtime wiring failed: " + e.getMessage(), e);
        }
    }
    
    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically tests that moves within boundaries and on empty positions are valid.
     */
    public void testMoveValidity() {
        // Create a rules instance to test move validation
        Rules rules = new Rules();
        
        // Test valid moves (within bounds and on empty position)
        assert rules.isValidMove(0, 0) : "Move at (0,0) should be valid";
        assert rules.isValidMove(7, 7) : "Move at (7,7) should be valid";
        assert rules.isValidMove(14, 14) : "Move at (14,14) should be valid";
        
        // Test invalid moves (out of bounds)
        assert !rules.isValidMove(-1, 0) : "Move at (-1,0) should be invalid";
        assert !rules.isValidMove(0, -1) : "Move at (0,-1) should be invalid";
        assert !rules.isValidMove(15, 0) : "Move at (15,0) should be invalid";
        assert !rules.isValidMove(0, 15) : "Move at (0,15) should be invalid";
        
        // Test invalid moves (occupied position)
        // First, make a move to occupy a position
        rules.updateBoard(7, 7, 1);
        assert !rules.isValidMove(7, 7) : "Move at (7,7) should be invalid after being occupied";
    }
}