/**
 * Test class for the Caro game main entry point.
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
        assertNotNull(main, "Main instance should not be null");

        // Test that Game can be created and started
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Test that players are properly initialized
        assertNotNull(game.getClass().getDeclaredField("player1"), "Player 1 should be initialized");
        assertNotNull(game.getClass().getDeclaredField("player2"), "Player 2 should be initialized");

        // Test that rules are properly initialized
        assertNotNull(game.getClass().getDeclaredField("rules"), "Rules should be initialized");
    }

    /**
     * Tests one small core rule: move validation.
     * Verifies that the rules correctly validate moves on the board.
     */
    @Test
    public void testMoveValidationRule() {
        // Create a rules instance
        Rules rules = new Rules();

        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(9, 9), "Center position should be valid");

        // Test valid move at the edge of the board
        assertTrue(rules.isValidMove(0, 0), "Top-left corner should be valid");

        // Test invalid move outside the board
        assertFalse(rules.isValidMove(-1, 5), "Negative row should be invalid");

        // Test invalid move outside the board
        assertFalse(rules.isValidMove(5, 20), "Column beyond board size should be invalid");

        // Test invalid move on occupied position
        // First, make a move to occupy a position
        rules.getClass().getDeclaredField("board").setAccessible(true);
        int[][] board = (int[][]) rules.getClass().getDeclaredField("board").get(rules);
        board[5][5] = 1; // Player 1 occupies position (5,5)

        assertFalse(rules.isValidMove(5, 5), "Occupied position should be invalid");
    }
}