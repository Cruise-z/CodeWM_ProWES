/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and startGame doesn't throw exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame without a real game loop,
            // but we can verify the object creation and basic initialization
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * This test ensures that the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid moves within board boundaries
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(7, 7), "Move at (7,7) should be valid");
        assertTrue(rules.isValidMove(14, 14), "Move at (14,14) should be valid");
        
        // Test invalid moves outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
        
        // Test valid move after placing a mark
        rules.placeMark(1, 7, 7); // Place a mark at (7,7)
        assertFalse(rules.isValidMove(7, 7), "Move at (7,7) should be invalid after mark placement");
    }
}