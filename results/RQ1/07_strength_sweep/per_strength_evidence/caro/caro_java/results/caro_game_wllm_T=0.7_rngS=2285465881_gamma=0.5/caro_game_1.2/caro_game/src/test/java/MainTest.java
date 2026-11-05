/**
 * Test class for the Caro game main functionality.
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
        
        // Verify that the game instance is properly initialized
        assert main != null : "Main instance should not be null";
        
        // Verify that the game can be started and ended without throwing exceptions
        try {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        } catch (Exception e) {
            assert false : "Game should start and end without exceptions: " + e.getMessage();
        }
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically tests that moves within the board boundaries and on empty cells are valid.
     */
    public void testMoveValidityRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test valid moves within board boundaries on empty cells
        assert rules.isValidMove(0, 0) : "Move at (0,0) should be valid";
        assert rules.isValidMove(7, 7) : "Move at (7,7) should be valid";
        assert rules.isValidMove(14, 14) : "Move at (14,14) should be valid";
        
        // Place a stone to make a cell occupied
        rules.placeStone(7, 7, 'X');
        
        // Test that the previously valid move is now invalid
        assert !rules.isValidMove(7, 7) : "Move at (7,7) should be invalid after placing a stone";
        
        // Test invalid moves outside board boundaries
        assert !rules.isValidMove(-1, 0) : "Move at (-1,0) should be invalid";
        assert !rules.isValidMove(0, -1) : "Move at (0,-1) should be invalid";
        assert !rules.isValidMove(15, 7) : "Move at (15,7) should be invalid";
        assert !rules.isValidMove(7, 15) : "Move at (7,15) should be invalid";
    }
}