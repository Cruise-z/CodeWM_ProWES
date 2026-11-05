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
        // Verify that Main can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game);
    }

    /**
     * Tests one small core rule: the validity of a move in the center of the board.
     * This ensures the Rules class properly validates moves.
     */
    @Test
    public void testValidMoveCenter() {
        // Create a new game to access the rules
        Game game = new Game();
        
        // Create an empty 19x19 board
        int[][] board = new int[19][19];
        
        // Test if a move at the center (9,9) is valid
        boolean isValid = game.getRules().isValidMove(board, 9, 9);
        
        // The move should be valid since the center position is empty
        assertTrue(isValid, "A move at the center of an empty board should be valid");
    }

    /**
     * Tests one small core rule: the validity of a move outside the board boundaries.
     * This ensures the Rules class properly rejects invalid coordinates.
     */
    @Test
    public void testInvalidMoveOutOfBounds() {
        // Create a new game to access the rules
        Game game = new Game();
        
        // Create an empty 19x19 board
        int[][] board = new int[19][19];
        
        // Test if a move outside the board boundaries is invalid
        boolean isValid = game.getRules().isValidMove(board, -1, 5);
        
        // The move should be invalid since the row is out of bounds
        assertFalse(isValid, "A move with negative row index should be invalid");
        
        // Test another boundary case
        isValid = game.getRules().isValidMove(board, 19, 5);
        
        // The move should be invalid since the row is out of bounds
        assertFalse(isValid, "A move with row index equal to board size should be invalid");
    }

    /**
     * Tests one small core rule: the validity of a move on an occupied position.
     * This ensures the Rules class properly rejects moves on occupied positions.
     */
    @Test
    public void testInvalidMoveOccupiedPosition() {
        // Create a new game to access the rules
        Game game = new Game();
        
        // Create a 19x19 board and occupy a position
        int[][] board = new int[19][19];
        board[5][5] = 1; // Occupied by player 1
        
        // Test if a move at the occupied position is invalid
        boolean isValid = game.getRules().isValidMove(board, 5, 5);
        
        // The move should be invalid since the position is already occupied
        assertFalse(isValid, "A move on an occupied position should be invalid");
    }
}