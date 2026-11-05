/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main class can be instantiated and the game can be started.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game);
        
        // Verify that the game is of the correct type
        assertTrue(main.game instanceof Game);
    }

    /**
     * Test the core rule: valid move validation.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), "Center position should be valid");
        
        // Test valid move at the edge of the board
        assertTrue(rules.isValidMove(0, 0), "Top-left corner should be valid");
        assertTrue(rules.isValidMove(14, 14), "Bottom-right corner should be valid");
        
        // Test invalid move - coordinates outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Negative row should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Negative column should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Row beyond board size should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Column beyond board size should be invalid");
        
        // Test invalid move - occupied position
        // Place a piece at position (5, 5)
        assertTrue(rules.placePiece(1, 5, 5), "First move should be valid");
        assertFalse(rules.isValidMove(5, 5), "Occupied position should be invalid");
    }
}