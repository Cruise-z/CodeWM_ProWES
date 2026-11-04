import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be instantiated and run without exceptions.
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainApplicationStartup() {
        // Just ensure the main method can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the Rules class,
     * specifically the validation of moves on the board.
     */
    @Test
    public void testRulesValidMove() {
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), "Center position should be valid");
        
        // Test valid move at edge of the board
        assertTrue(rules.isValidMove(0, 0), "Top-left corner should be valid");
        assertTrue(rules.isValidMove(14, 14), "Bottom-right corner should be valid");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 5), "Negative row should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Negative column should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Row beyond board should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Column beyond board should be invalid");
        
        // Test invalid move on occupied cell
        rules.placePiece(7, 7, 'X');
        assertFalse(rules.isValidMove(7, 7), "Occupied cell should be invalid");
    }
}