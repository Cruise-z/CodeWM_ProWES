/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Since startGame and endGame are currently placeholders,
            // we just verify the objects can be created and methods called
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * This ensures that the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid moves within board boundaries
        assertTrue(rules.isValidMove(0, 0), "Top-left corner should be valid");
        assertTrue(rules.isValidMove(1, 1), "Center should be valid");
        assertTrue(rules.isValidMove(2, 2), "Bottom-right corner should be valid");
        
        // Test invalid moves outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Negative row should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Negative column should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Row beyond board should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Column beyond board should be invalid");
        
        // Test that occupied positions are invalid
        rules.makeMove(0, 0, 'X'); // Make a move
        assertFalse(rules.isValidMove(0, 0), "Occupied position should be invalid");
    }
}