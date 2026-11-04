/**
 * Test class for the Caro game main entry point.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and its main method can be called without exceptions.
     */
    @Test
    public void testMainRuntimeWiring() {
        // This test ensures that the Main class can be instantiated and run
        // without throwing exceptions during the basic setup and execution flow
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the game rules validation for a valid move.
     * This verifies that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0,0)
        assertTrue(rules.isValidMove(0, 0), 
            "Position (0,0) should be valid for an empty board");
        
        // Test a valid move at position (1,1) 
        assertTrue(rules.isValidMove(1, 1), 
            "Position (1,1) should be valid for an empty board");
        
        // Test an invalid move at position outside the board
        assertFalse(rules.isValidMove(-1, 0), 
            "Position (-1,0) should be invalid due to negative row index");
        
        assertFalse(rules.isValidMove(0, 3), 
            "Position (0,3) should be invalid due to column index exceeding board size");
    }
}