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
        // Create an instance of the main class
        Main main = new Main();
        
        // Verify that the game instance is properly initialized
        // Note: We cannot directly access private members, so we test through public methods
        // The test passes if no exception is thrown during instantiation and startGame()
        main.game = new Game();
        main.game.startGame();
    }
    
    /**
     * Tests one small core rule: move validation.
     * This ensures that the Rules class correctly validates moves on the board.
     */
    public void testMoveValidation() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        boolean validMove = rules.isValidMove(7, 7);
        assert validMove : "Valid move at center position should return true";
        
        // Test invalid move outside board boundaries
        boolean invalidMove1 = rules.isValidMove(-1, 5);
        assert !invalidMove1 : "Invalid move with negative row should return false";
        
        boolean invalidMove2 = rules.isValidMove(15, 5);
        assert !invalidMove2 : "Invalid move with row exceeding board size should return false";
        
        boolean invalidMove3 = rules.isValidMove(5, -1);
        assert !invalidMove3 : "Invalid move with negative column should return false";
        
        boolean invalidMove4 = rules.isValidMove(5, 15);
        assert !invalidMove4 : "Invalid move with column exceeding board size should return false";
        
        // Test placing a move and then validating the same position
        rules.placeMove(7, 7, 1); // Player 1 places a move
        boolean occupiedMove = rules.isValidMove(7, 7);
        assert !occupiedMove : "Move on already occupied position should return false";
    }
}