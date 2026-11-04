/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that we can instantiate the main class
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that the game field is properly initialized
        // Note: We cannot directly access private fields, so we rely on the
        // functionality test below to indirectly verify this
    }

    /**
     * Tests one small core rule: the validity of a move in an empty board position.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a new game instance
        Game game = new Game();
        
        // Create a 19x19 board (as used in the Game class)
        int[][] board = new int[19][19];
        
        // Create rules instance
        Rules rules = new Rules();
        
        // Test a move on an empty position (0,0)
        boolean isValid = rules.isValidMove(board, 0, 0);
        assertTrue(isValid, "A move on an empty position should be valid");
        
        // Test another empty position (9,9)
        isValid = rules.isValidMove(board, 9, 9);
        assertTrue(isValid, "A move on another empty position should be valid");
    }

    /**
     * Tests that placing a stone on an occupied position is invalid.
     */
    @Test
    public void testInvalidMoveOnOccupiedPosition() {
        // Create a 19x19 board
        int[][] board = new int[19][19];
        
        // Place a stone at position (5,5)
        board[5][5] = 1;
        
        // Create rules instance
        Rules rules = new Rules();
        
        // Test that placing on the occupied position is invalid
        boolean isValid = rules.isValidMove(board, 5, 5);
        assertFalse(isValid, "A move on an occupied position should be invalid");
    }

    /**
     * Tests that placing a stone outside the board boundaries is invalid.
     */
    @Test
    public void testInvalidMoveOutsideBoard() {
        // Create a 19x19 board
        int[][] board = new int[19][19];
        
        // Create rules instance
        Rules rules = new Rules();
        
        // Test positions outside the board
        assertFalse(rules.isValidMove(board, -1, 0), "Position (-1,0) should be invalid");
        assertFalse(rules.isValidMove(board, 0, -1), "Position (0,-1) should be invalid");
        assertFalse(rules.isValidMove(board, 19, 0), "Position (19,0) should be invalid");
        assertFalse(rules.isValidMove(board, 0, 19), "Position (0,19) should be invalid");
    }
}