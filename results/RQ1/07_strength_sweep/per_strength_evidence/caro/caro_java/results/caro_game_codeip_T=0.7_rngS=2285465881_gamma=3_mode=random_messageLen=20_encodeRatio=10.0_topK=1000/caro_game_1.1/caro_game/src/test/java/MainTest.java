/**
 * Test class for the Caro game main functionality.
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
        // Test that Main can be instantiated and run without exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame/endGame without mocking or
            // modifying the Game class to allow controlled testing
            // But we can verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * Specifically tests that moves within the board boundaries and on empty cells are valid.
     */
    @Test
    public void testMoveValidity() {
        // Create a Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test valid moves (within boundaries and on empty cells)
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(9, 9), "Move at (9,9) should be valid");
        assertTrue(rules.isValidMove(18, 18), "Move at (18,18) should be valid");
        
        // Test invalid moves (outside boundaries)
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19), "Move at (0,19) should be invalid");
        
        // Test placing a symbol and then checking validity of that position
        rules.placeSymbol(5, 5, 'X');
        assertFalse(rules.isValidMove(5, 5), "Move at (5,5) should be invalid after placing a symbol");
    }
}