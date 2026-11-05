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
        // Test that we can create a Main instance and call its methods
        Main main = new Main();
        assertNotNull(main);
        
        // Since startGame and endGame currently just print messages,
        // we verify they don't throw exceptions
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the Rules class.
     * Specifically tests that a valid move on an empty board returns true.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test a valid move on an empty board position
        boolean result = rules.isValidMove(7, 7, 'X');
        assertTrue(result, "A move on an empty board position should be valid");
        
        // Test an invalid move - position outside board boundaries
        result = rules.isValidMove(15, 7, 'X');
        assertFalse(result, "A move outside board boundaries should be invalid");
        
        // Test an invalid move - position already occupied
        rules.placeSymbol(7, 7, 'O');
        result = rules.isValidMove(7, 7, 'X');
        assertFalse(result, "A move on an occupied position should be invalid");
    }
}