/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Test one small core rule: the validity of moves on the game board.
     * This ensures that the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), "Center move should be valid");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 5), "Negative row should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Row beyond board size should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Negative column should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Column beyond board size should be invalid");
        
        // Test valid move at board edge
        assertTrue(rules.isValidMove(0, 0), "Corner move should be valid");
        assertTrue(rules.isValidMove(14, 14), "Opposite corner move should be valid");
        
        // Test placing a move and then checking validity of the same position
        rules.placeMove(7, 7, 1);
        assertFalse(rules.isValidMove(7, 7), "Occupied position should be invalid");
    }
}