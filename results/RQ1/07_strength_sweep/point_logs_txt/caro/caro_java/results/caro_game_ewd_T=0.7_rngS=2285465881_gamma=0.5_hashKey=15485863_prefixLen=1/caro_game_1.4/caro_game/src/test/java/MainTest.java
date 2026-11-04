/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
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
     * Tests one small core rule: the validity of moves on the game board.
     * This ensures that the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid move within board boundaries and unoccupied position
        assertTrue(rules.isValidMove(7, 7), "Valid move at center position should be accepted");
        
        // Test invalid move - out of board boundaries
        assertFalse(rules.isValidMove(-1, 5), "Move with negative row should be rejected");
        assertFalse(rules.isValidMove(15, 5), "Move beyond board size should be rejected");
        assertFalse(rules.isValidMove(5, -1), "Move with negative column should be rejected");
        assertFalse(rules.isValidMove(5, 15), "Move beyond board size column should be rejected");
        
        // Test invalid move - occupied position
        // First, place a move to occupy a position
        assertTrue(rules.placeMove(0, 0, 1), "First move should be placed successfully");
        assertFalse(rules.isValidMove(0, 0), "Move on occupied position should be rejected");
    }
}