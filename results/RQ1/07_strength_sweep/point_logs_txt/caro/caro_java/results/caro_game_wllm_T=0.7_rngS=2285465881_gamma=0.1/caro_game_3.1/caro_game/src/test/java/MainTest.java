/**
 * Test class for the Caro game protocol.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test the basic runtime wiring by ensuring the main class can be instantiated
     * and the game starts without throwing exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // This test ensures that the basic runtime setup works correctly
        // by verifying that we can create instances and call methods without exceptions
        
        // Test that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Test that Players can be instantiated
        Player player1 = new Player('X');
        Player player2 = new Player('O');
        assertNotNull(player1, "Player 1 instance should not be null");
        assertNotNull(player2, "Player 2 instance should not be null");
        
        // Test that Rules can be instantiated
        Rules rules = new Rules();
        assertNotNull(rules, "Rules instance should not be null");
        
        // Test that the game board is properly initialized
        char[][] board = game.getBoard(); // This method needs to be added to Game class
        assertNotNull(board, "Board should not be null");
        assertEquals(19, board.length, "Board should have 19 rows");
        assertEquals(19, board[0].length, "Board should have 19 columns");
    }

    /**
     * Test one small core rule: move validation.
     * This verifies that the rules correctly validate moves.
     */
    @Test
    public void testMoveValidation() {
        // Create a game instance to access the rules
        Game game = new Game();
        Rules rules = game.getRules(); // This method needs to be added to Game class
        
        // Test valid move
        char[][] board = new char[19][19];
        // Initialize board with empty spaces
        for (int i = 0; i < 19; i++) {
            for (int j = 0; j < 19; j++) {
                board[i][j] = ' ';
            }
        }
        
        assertTrue(rules.isValidMove(board, 0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(board, 18, 18), "Move at (18,18) should be valid");
        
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