/**
 * Test class for the Caro game main functionality.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main class can be instantiated
        Main main = new Main();
        assertNotNull(main, "Main instance should not be null");
        
        // Verify that Game instance is created correctly
        // Note: We cannot directly test startGame() without mocking input,
        // but we can verify the object creation and basic setup
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
    }

    /**
     * Test one small core rule: the validity of moves on the board.
     * This verifies that the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testMoveValidation() {
        // Create a game instance to access the rules
        Game game = new Game();
        Rules rules = game.new Rules(); // Accessing inner class Rules
        
        // Test valid move on empty board
        char[][] board = new char[19][19];
        for (int i = 0; i < 19; i++) {
            for (int j = 0; j < 19; j++) {
                board[i][j] = ' ';
            }
        }
        
        assertTrue(rules.isValidMove(board, 0, 0), "Move at (0,0) should be valid on empty board");
        assertTrue(rules.isValidMove(board, 18, 18), "Move at (18,18) should be valid on empty board");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(board, -1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(board, 0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(board, 19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(board, 0, 19), "Move at (0,19) should be invalid");
        
        // Test invalid move - occupied cell
        board[5][5] = 'X';
        assertFalse(rules.isValidMove(board, 5, 5), "Move at (5,5) should be invalid when occupied");
    }
}