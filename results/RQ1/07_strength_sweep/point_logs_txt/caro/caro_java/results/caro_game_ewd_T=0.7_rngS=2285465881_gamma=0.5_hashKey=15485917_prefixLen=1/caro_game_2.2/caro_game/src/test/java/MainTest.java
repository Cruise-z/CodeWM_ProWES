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
            // Since startGame and endGame are currently placeholders,
            // we just verify they don't throw exceptions
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: valid move validation.
     * This ensures that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move in an empty cell is valid
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid when cell is empty");
        
        // Make a move to occupy the cell
        rules.makeMove(0, 0, 'X');
        
        // Test that a move in an occupied cell is invalid
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid when cell is occupied");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Move at (3,0) should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Move at (0,3) should be invalid");
    }
}