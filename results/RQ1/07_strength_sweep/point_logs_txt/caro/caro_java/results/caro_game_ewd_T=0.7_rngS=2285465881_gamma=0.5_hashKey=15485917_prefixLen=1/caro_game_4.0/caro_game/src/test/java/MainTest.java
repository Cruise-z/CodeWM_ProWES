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
            game.startGame();
            game.endGame();
        });
    }

    /**
     * Tests one small core rule: checking that the Rules class correctly
     * identifies valid moves on an empty board.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) on an empty board is valid
        assertTrue(rules.isValidMove(0, 0), "Move at (0, 0) should be valid on empty board");
        
        // Test that a move at position (7, 7) on an empty board is valid
        assertTrue(rules.isValidMove(7, 7), "Move at (7, 7) should be valid on empty board");
        
        // Test that a move outside board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1, 0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0, -1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15, 0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0, 15) should be invalid");
    }
}