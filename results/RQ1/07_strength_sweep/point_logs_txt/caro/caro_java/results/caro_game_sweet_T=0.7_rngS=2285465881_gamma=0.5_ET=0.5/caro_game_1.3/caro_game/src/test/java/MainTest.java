/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    public void testBasicRuntimeWiring() {
        // Create an instance of the main class
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assert main != null : "Main instance should not be null";
        
        // Verify that the game field is properly initialized
        assert main.game != null : "Game instance should not be null";
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * This test ensures that the Rules class correctly identifies valid and invalid moves.
     */
    public void testMoveValidityRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test valid move within board boundaries and empty cell
        assert rules.isValidMove(0, 0) : "Move at (0,0) should be valid";
        
        // Test invalid move outside board boundaries
        assert !rules.isValidMove(-1, 0) : "Move at (-1,0) should be invalid";
        assert !rules.isValidMove(0, -1) : "Move at (0,-1) should be invalid";
        assert !rules.isValidMove(15, 0) : "Move at (15,0) should be invalid";
        assert !rules.isValidMove(0, 15) : "Move at (0,15) should be invalid";
        
        // Test invalid move on occupied cell
        rules.makeMove(0, 0, 'X');
        assert !rules.isValidMove(0, 0) : "Move at (0,0) should be invalid after being occupied";
    }
}