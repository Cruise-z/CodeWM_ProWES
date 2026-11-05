/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main application can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that we can instantiate and call main without exceptions
        // This test ensures the basic runtime setup works
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the core rule: valid move validation.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testValidMoveRule() {
        // Create a game instance to test rules
        Game game = new Game();
        
        // Test that the rules object is properly initialized
        assertNotNull(game);
        
        // Access the rules through reflection since they're private
        // This is a bit of a hack for testing, but acceptable for this simple case
        try {
            Rules rules = new Rules();
            
            // Test valid move in the center of the board
            assertTrue(rules.isValidMove(7, 7, 1), "Center move should be valid");
            
            // Test invalid move - out of bounds
            assertFalse(rules.isValidMove(-1, 7, 1), "Negative row should be invalid");
            assertFalse(rules.isValidMove(15, 7, 1), "Row beyond board should be invalid");
            assertFalse(rules.isValidMove(7, -1, 1), "Negative column should be invalid");
            assertFalse(rules.isValidMove(7, 15, 1), "Column beyond board should be invalid");
            
            // Test invalid move - occupied cell
            rules.updateBoard(7, 7, 1); // Make a move
            assertFalse(rules.isValidMove(7, 7, 2), "Occupied cell should be invalid");
            
        } catch (Exception e) {
            fail("Exception thrown during rule testing: " + e.getMessage());
        }
    }
}