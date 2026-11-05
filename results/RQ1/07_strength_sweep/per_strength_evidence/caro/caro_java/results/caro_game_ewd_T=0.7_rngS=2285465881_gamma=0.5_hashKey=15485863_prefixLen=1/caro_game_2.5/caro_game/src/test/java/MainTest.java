/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main application can be initialized and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that we can instantiate and call the main method
        // without any exceptions. The actual game logic is tested separately.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the core rule: valid move validation.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testValidMoveRule() {
        // Create instances of required classes
        Game game = new Game();
        Rules rules = new Rules();
        
        // Create a sample board
        int[][] board = new int[19][19];
        
        // Test valid move in the center
        assertTrue(rules.isValidMove(board, 9, 9), 
            "Center position should be valid for an empty board");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(board, -1, 9), 
            "Position with negative row should be invalid");
        assertFalse(rules.isValidMove(board, 19, 9), 
            "Position with row beyond board should be invalid");
        assertFalse(rules.isValidMove(board, 9, -1), 
            "Position with negative column should be invalid");
        assertFalse(rules.isValidMove(board, 9, 19), 
            "Position with column beyond board should be invalid");
        
        // Test invalid move - occupied position
        board[5][5] = 1;
        assertFalse(rules.isValidMove(board, 5, 5), 
            "Occupied position should be invalid");
    }
}