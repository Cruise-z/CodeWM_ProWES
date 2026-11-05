/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
        
        // Verify that Game can be instantiated and methods can be called
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game);
            // Call startGame and endGame to ensure they don't throw exceptions
            game.startGame();
            game.endGame();
        });
    }

    /**
     * Tests one small core rule: valid moves are accepted by the rules engine.
     */
    @Test
    public void testValidMoveRule() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test that a move in an empty cell is valid
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(1, 1), "Move at (1,1) should be valid");
        assertTrue(rules.isValidMove(2, 2), "Move at (2,2) should be valid");
        
        // Test that placing a symbol works
        assertTrue(rules.placeSymbol(0, 0, 'X'), "Should be able to place X at (0,0)");
        
        // Test that a move in an occupied cell is invalid
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after placing a symbol");
    }
}