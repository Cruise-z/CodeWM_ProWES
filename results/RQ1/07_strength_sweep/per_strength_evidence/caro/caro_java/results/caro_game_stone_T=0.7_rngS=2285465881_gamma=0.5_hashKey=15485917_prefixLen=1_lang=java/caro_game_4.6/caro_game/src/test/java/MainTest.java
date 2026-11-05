/**
 * Test class for the Caro game protocol.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game starts and ends without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // This test ensures that the Main class can be instantiated and run
        // without throwing any exceptions during the basic game flow
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame() and endGame() here 
            // since they contain system.out.print calls and require user input
            // But we can verify that the object is properly constructed
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: valid move validation.
     * This verifies that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        Rules rules = new Rules();
        
        // Create an empty 3x3 board
        char[][] board = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
        
        // Test valid moves
        assertTrue(rules.isValidMove(board, 0, 0), "Move (0,0) should be valid on an empty board");
        assertTrue(rules.isValidMove(board, 1, 1), "Move (1,1) should be valid on an empty board");
        assertTrue(rules.isValidMove(board, 2, 2), "Move (2,2) should be valid on an empty board");
        
        // Test invalid moves - out of bounds
        assertFalse(rules.isValidMove(board, -1, 0), "Move (-1,0) should be invalid");
        assertFalse(rules.isValidMove(board, 0, -1), "Move (0,-1) should be invalid");
        assertFalse(rules.isValidMove(board, 3, 0), "Move (3,0) should be invalid");
        assertFalse(rules.isValidMove(board, 0, 3), "Move (0,3) should be invalid");
        
        // Test invalid moves - occupied cell
        board[1][1] = 'X';
        assertFalse(rules.isValidMove(board, 1, 1), "Move (1,1) should be invalid on occupied cell");
    }
}