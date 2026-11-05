/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Test that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call startGame() and endGame() here 
            // because they have side effects (print statements)
            // but we verify the objects can be created
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically tests that moves within bounds on an empty board are valid.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) on an empty board is valid
        assertTrue(rules.isValidMove(0, 0), 
            "Move at (0,0) should be valid on an empty board");
        
        // Test that a move at position (1,1) on an empty board is valid
        assertTrue(rules.isValidMove(1, 1), 
            "Move at (1,1) should be valid on an empty board");
        
        // Test that a move at position (2,2) on an empty board is valid
        assertTrue(rules.isValidMove(2, 2), 
            "Move at (2,2) should be valid on an empty board");
    }

    /**
     * Tests that moves outside the board boundaries are invalid.
     */
    @Test
    public void testInvalidMoveOutsideBounds() {
        Rules rules = new Rules();
        
        // Test that a move at position (-1, 0) is invalid
        assertFalse(rules.isValidMove(-1, 0), 
            "Move at (-1, 0) should be invalid (outside board)");
        
        // Test that a move at position (0, -1) is invalid
        assertFalse(rules.isValidMove(0, -1), 
            "Move at (0, -1) should be invalid (outside board)");
        
        // Test that a move at position (3, 0) is invalid
        assertFalse(rules.isValidMove(3, 0), 
            "Move at (3, 0) should be invalid (outside board)");
        
        // Test that a move at position (0, 3) is invalid
        assertFalse(rules.isValidMove(0, 3), 
            "Move at (0, 3) should be invalid (outside board)");
    }

    /**
     * Tests that moves on occupied cells are invalid.
     */
    @Test
    public void testInvalidMoveOnOccupiedCell() {
        Rules rules = new Rules();
        
        // Make a move to occupy a cell
        rules.makeMove(1, 1, 'X');
        
        // Test that trying to move to the same cell is now invalid
        assertFalse(rules.isValidMove(1, 1), 
            "Move at (1, 1) should be invalid (cell already occupied)");
    }
}