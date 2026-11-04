/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies basic runtime wiring and one small core rule.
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
        // Test that we can create a Main instance and call its methods
        Main main = new Main();
        assertNotNull(main);
        
        // Since startGame and endGame just print messages in the current implementation,
        // we can't easily test their behavior without mocking System.out
        // But we can verify they don't throw exceptions
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests a small core rule: the validity of moves on the game board.
     * Specifically tests that moves within bounds and on empty cells are valid,
     * while moves outside bounds or on occupied cells are invalid.
     */
    @Test
    public void testCoreRuleMoveValidation() {
        // Create a new Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test valid moves (within bounds and on empty cell)
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(9, 9), "Move at (9,9) should be valid");
        assertTrue(rules.isValidMove(18, 18), "Move at (18,18) should be valid");
        
        // Make a move to occupy a cell
        rules.makeMoveOnBoard(9, 9, 'X');
        
        // Test invalid moves (outside bounds)
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19), "Move at (0,19) should be invalid");
        
        // Test invalid move (occupied cell)
        assertFalse(rules.isValidMove(9, 9), "Move at (9,9) should be invalid (occupied)");
    }
}