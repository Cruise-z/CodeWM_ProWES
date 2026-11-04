/**
 * Protocol-level test for the Caro game.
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
        // Verify that we can instantiate the main class
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that the game can be initialized
        assertNotNull(main.game);
    }

    /**
     * Test one small core rule: the validity of a move in the center of the board.
     * This ensures the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveInCenter() {
        // Create a new game to access the rules
        Game game = new Game();
        
        // Create an empty 19x19 board
        int[][] board = new int[19][19];
        
        // Test that a move in the center is valid
        assertTrue(game.rules.isValidMove(board, 9, 9));
        
        // Test that a move outside the board is invalid
        assertFalse(game.rules.isValidMove(board, -1, 9));
        assertFalse(game.rules.isValidMove(board, 19, 9));
        assertFalse(game.rules.isValidMove(board, 9, -1));
        assertFalse(game.rules.isValidMove(board, 9, 19));
        
        // Test that a move on an occupied position is invalid
        board[9][9] = 1;
        assertFalse(game.rules.isValidMove(board, 9, 9));
    }

    /**
     * Test win condition checking for a horizontal win.
     * This verifies that the Rules class correctly identifies a winning condition.
     */
    @Test
    public void testHorizontalWin() {
        // Create a new game to access the rules
        Game game = new Game();
        
        // Create a board and place 5 consecutive stones horizontally for player 1
        int[][] board = new int[19][19];
        board[9][7] = 1;
        board[9][8] = 1;
        board[9][9] = 1;
        board[9][10] = 1;
        board[9][11] = 1;
        
        // Check that player 1 has won
        assertTrue(game.rules.checkWinCondition(board, 9, 11, 1));
    }

    /**
     * Test win condition checking for a vertical win.
     * This verifies that the Rules class correctly identifies a winning condition.
     */
    @Test
    public void testVerticalWin() {
        // Create a new game to access the rules
        Game game = new Game();
        
        // Create a board and place 5 consecutive stones vertically for player 2
        int[][] board = new int[19][19];
        board[7][9] = 2;
        board[8][9] = 2;
        board[9][9] = 2;
        board[10][9] = 2;
        board[11][9] = 2;
        
        // Check that player 2 has won
        assertTrue(game.rules.checkWinCondition(board, 11, 9, 2));
    }
}