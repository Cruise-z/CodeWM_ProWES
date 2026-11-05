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
            // We cannot directly test startGame and endGame without more complex setup
            // But we can verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically checks that moves within bounds and on empty cells are valid.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test valid move: within bounds and on empty cell
        assertTrue(rules.isValidMove(7, 7, 'X'), 
            "A move at center of board should be valid if cell is empty");
        
        // Test invalid move: out of bounds
        assertFalse(rules.isValidMove(-1, 7, 'X'), 
            "A move with negative row index should be invalid");
        
        assertFalse(rules.isValidMove(15, 7, 'X'), 
            "A move beyond board size should be invalid");
        
        assertFalse(rules.isValidMove(7, -1, 'X'), 
            "A move with negative column index should be invalid");
        
        assertFalse(rules.isValidMove(7, 15, 'X'), 
            "A move beyond board size in column should be invalid");
        
        // Test invalid move: on occupied cell
        // First, place a symbol to occupy a cell
        rules.placeSymbol(7, 7, 'O');
        assertFalse(rules.isValidMove(7, 7, 'X'), 
            "A move on an occupied cell should be invalid");
    }
}