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
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game);
        
        // Verify that the game can be started and ended without throwing exceptions
        assertDoesNotThrow(() -> {
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: validating that a move is valid when the position
     * is within bounds and the cell is empty.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a game instance to access the rules
        Game game = new Game();
        
        // Get the rules from the game
        Rules rules = game.rules;
        
        // Test a valid move at position (0, 0) which should be valid
        assertTrue(rules.isValidMove(0, 0), 
            "A move at position (0, 0) should be valid since it's within bounds and the cell is empty");
        
        // Test another valid move at position (18, 18)
        assertTrue(rules.isValidMove(18, 18),
            "A move at position (18, 18) should be valid since it's within bounds and the cell is empty");
        
        // Place a symbol at (0, 0) to make it invalid for future moves
        rules.placeSymbol(0, 0, 'X');
        
        // Test that the same position is now invalid
        assertFalse(rules.isValidMove(0, 0),
            "A move at position (0, 0) should be invalid after placing a symbol there");
    }
}