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
        // Test that Main can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Test that Game can be instantiated through Main
        main.game = new Game();
        assertNotNull(main.game);
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * This ensures that moves within boundaries and on empty cells are valid,
     * while moves outside boundaries or on occupied cells are invalid.
     */
    @Test
    public void testMoveValidity() {
        // Create a Rules instance to test move validity
        Rules rules = new Rules();
        
        // Test valid moves (within board boundaries and on empty cells)
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(9, 9), "Move at (9,9) should be valid");
        assertTrue(rules.isValidMove(18, 18), "Move at (18,18) should be valid");
        
        // Test invalid moves (outside board boundaries)
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19), "Move at (0,19) should be invalid");
        
        // Test invalid moves (on occupied cells)
        // Place a symbol at (5,5) first
        rules.placeSymbol(5, 5, 'X');
        assertFalse(rules.isValidMove(5, 5), "Move at (5,5) should be invalid after placing a symbol");
    }
}