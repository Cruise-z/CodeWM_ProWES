/**
 * Test class for the Caro game main entry point.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main method can be called
     * without throwing exceptions and that the game starts and ends properly.
     */
    @Test
    public void testRuntimeWiring() {
        // Since Main.main() is static and doesn't throw exceptions in our simple implementation,
        // we can directly call it to verify basic runtime wiring
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * This test ensures that the Rules class correctly validates moves.
     */
    @Test
    public void testMoveValidation() {
        // Create a new Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test valid move within board boundaries
        assertTrue(rules.isValidMove(0, 0), "Valid move at (0,0) should be accepted");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Invalid move at (-1,0) should be rejected");
        assertFalse(rules.isValidMove(0, -1), "Invalid move at (0,-1) should be rejected");
        assertFalse(rules.isValidMove(15, 0), "Invalid move at (15,0) should be rejected");
        assertFalse(rules.isValidMove(0, 15), "Invalid move at (0,15) should be rejected");
        
        // Test invalid move on occupied cell
        rules.placePiece(0, 0); // Place a piece at (0,0)
        assertFalse(rules.isValidMove(0, 0), "Move at occupied cell (0,0) should be rejected");
    }
}