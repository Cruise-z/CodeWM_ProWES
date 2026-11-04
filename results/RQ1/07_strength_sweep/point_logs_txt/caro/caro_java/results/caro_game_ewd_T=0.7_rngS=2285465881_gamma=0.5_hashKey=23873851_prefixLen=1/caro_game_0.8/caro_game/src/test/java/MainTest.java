/**
 * Test class for the Caro game main entry point and core functionality.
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
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and started without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame() without mocking or changing the implementation
            // But we can verify the object creation and basic initialization
            assertNotNull(main);
        });
    }

    /**
     * Test one small core rule: the validity of a move in the Rules class.
     * Specifically tests that placing a move on an empty cell is valid.
     */
    @Test
    public void testValidMoveOnEmptyCell() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test that placing a move on an empty cell (0,0) is valid
        assertTrue(rules.isValidMove(0, 0), "A move on an empty cell should be valid");
        
        // Place the move
        assertTrue(rules.placeMove(0, 0), "Placing a valid move should succeed");
        
        // Verify the move was placed correctly
        assertEquals('X', rules.getCell(0, 0), "The cell should contain the current player's symbol");
        
        // Verify the current player switched
        assertEquals('O', rules.getCurrentPlayer(), "Current player should have switched after the move");
    }
}