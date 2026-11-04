/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring of the Caro game.
     * Verifies that the main entry point can be called without exceptions
     * and that the game objects are properly initialized.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Create an instance of the main class
        Main main = new Main();
        
        // Verify that we can instantiate the main class
        assertNotNull(main, "Main class should be instantiable");
        
        // Test that we can call startGame and endGame without throwing exceptions
        assertDoesNotThrow(() -> {
            main.startGame();
            main.endGame();
        }, "Start and end game methods should not throw exceptions");
    }

    /**
     * Tests one small core rule of the Caro game.
     * Specifically tests that a valid move is correctly identified by the rules.
     */
    @Test
    public void testValidMoveRule() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) with symbol 'X' is valid
        assertTrue(rules.isValidMove(0, 0, 'X'), 
            "A move at an empty position should be valid");
        
        // Test that a move at the same position is invalid (already occupied)
        rules.placeSymbol(0, 0, 'X');
        assertFalse(rules.isValidMove(0, 0, 'O'), 
            "A move at an occupied position should be invalid");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0, 'X'), 
            "A move with negative row coordinate should be invalid");
        assertFalse(rules.isValidMove(0, -1, 'X'), 
            "A move with negative column coordinate should be invalid");
        assertFalse(rules.isValidMove(15, 0, 'X'), 
            "A move with row coordinate exceeding board size should be invalid");
        assertFalse(rules.isValidMove(0, 15, 'X'), 
            "A move with column coordinate exceeding board size should be invalid");
    }
}