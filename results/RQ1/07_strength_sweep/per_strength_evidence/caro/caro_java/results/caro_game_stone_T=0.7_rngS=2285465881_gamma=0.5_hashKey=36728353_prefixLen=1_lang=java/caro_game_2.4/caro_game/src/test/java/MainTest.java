/**
 * Test class for the Caro game main entry point and basic functionality.
 * This test verifies the runtime wiring and a small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Test that Main class can be instantiated
        Main main = new Main();
        assertNotNull(main, "Main class should be instantiable");

        // Test that Game can be created through Main
        main.game = new Game();
        assertNotNull(main.game, "Game should be instantiable through Main");
    }

    /**
     * Tests a small core rule: valid move validation.
     * This ensures the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid moves within board boundaries
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(9, 9), "Move at (9,9) should be valid");
        assertTrue(rules.isValidMove(18, 18), "Move at (18,18) should be valid");
        
        // Test invalid moves outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19), "Move at (0,19) should be invalid");
        
        // Test invalid moves on occupied positions
        rules.placePiece(5, 5, 1); // Place a piece at (5,5)
        assertFalse(rules.isValidMove(5, 5), "Move at (5,5) should be invalid after occupation");
    }
}