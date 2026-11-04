/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main application can be initialized and run without exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testMainApplicationInitialization() {
        // Simply verify that the Main class can be instantiated and its main method can be called
        // without throwing any exceptions. This ensures basic runtime wiring works.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the core rule: valid moves are accepted.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testValidMoveIsAccepted() {
        // Create a game instance to test the rules
        Game game = new Game();
        
        // Get the rules instance from the game
        Rules rules = game.getRules(); // This requires adding a getter in Game class
        
        // Test a valid move at position (7, 7) for player 1
        boolean isValid = rules.isValidMove(7, 7, 1);
        
        assertTrue(isValid, "A move at an empty board position should be valid");
    }
}