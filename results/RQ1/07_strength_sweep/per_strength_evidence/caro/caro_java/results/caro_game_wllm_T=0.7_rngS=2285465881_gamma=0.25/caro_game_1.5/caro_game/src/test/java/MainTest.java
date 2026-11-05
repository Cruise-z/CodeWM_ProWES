/**
 * Test class for the Caro game main components.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main class can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that Game instance can be created
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that Players can be created
        Player player1 = new Player("Player 1");
        Player player2 = new Player("Player 2");
        assertNotNull(player1);
        assertNotNull(player2);
        
        // Verify that Rules can be created
        Rules rules = new Rules();
        assertNotNull(rules);
    }

    /**
     * Tests one small core rule: checking if a move is valid on the board.
     * This test ensures the Rules.isValidMove method works correctly
     * for valid and invalid positions.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance with default board size
        Rules rules = new Rules();
        
        // Test valid moves within board boundaries
        assertTrue(rules.isValidMove(0, 0), "Top-left corner should be valid");
        assertTrue(rules.isValidMove(7, 7), "Center position should be valid");
        assertTrue(rules.isValidMove(14, 14), "Bottom-right corner should be valid");
        
        // Test invalid moves outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Negative row should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Negative column should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Row beyond board should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Column beyond board should be invalid");
        
        // Test that a move is valid even if the cell is occupied (this is about position validity, not occupancy)
        // We'll test this by recording a move and then checking if the position is still valid
        rules.recordMove(7, 7, 1); // Player 1 makes a move at center
        assertTrue(rules.isValidMove(7, 7), "Position should still be valid even after being occupied (position check)");
    }
}