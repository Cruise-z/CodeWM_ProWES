/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main entry point can be invoked without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainEntryPoint() {
        // Simply invoke the main method to ensure no exceptions occur
        // This test ensures the runtime bootstrap works correctly
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic game flow and player interaction.
     * This verifies one small core rule: player move validation.
     */
    @Test
    public void testPlayerMoveValidation() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that players are properly initialized
        assertNotNull(game);
        
        // Test that player objects are created correctly
        // Note: We cannot directly access private fields, so we test through methods
        Player player1 = new Player(1);
        Player player2 = new Player(2);
        
        assertEquals(1, player1.getPlayerId());
        assertEquals(2, player2.getPlayerId());
        
        // Test player move functionality
        String move1 = player1.makeMove();
        String move2 = player2.makeMove();
        
        assertTrue(move1.contains("Player 1"));
        assertTrue(move2.contains("Player 2"));
    }

    /**
     * Test the game rules validation for a valid move.
     * This verifies the core rule implementation.
     */
    @Test
    public void testValidMoveRule() {
        // Create rules instance
        Rules rules = new Rules();
        
        // Test a valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7));
        
        // Test invalid moves outside the board boundaries
        assertFalse(rules.isValidMove(-1, 7));
        assertFalse(rules.isValidMove(15, 7));
        assertFalse(rules.isValidMove(7, -1));
        assertFalse(rules.isValidMove(7, 15));
        
        // Test invalid move on an occupied position
        // First, place a mark
        rules.placeMark(7, 7, 1);
        // Then try to place another mark on the same position
        assertFalse(rules.isValidMove(7, 7));
    }

    /**
     * Test the win condition checking functionality.
     * This verifies another core rule implementation.
     */
    @Test
    public void testWinCondition() {
        Rules rules = new Rules();
        
        // Place 4 marks in a row horizontally for player 1
        rules.placeMark(7, 3, 1);
        rules.placeMark(7, 4, 1);
        rules.placeMark(7, 5, 1);
        rules.placeMark(7, 6, 1);
        
        // Check if player 1 wins with a 5-in-a-row
        assertTrue(rules.checkWinCondition(7, 7, 1));
        
        // Reset board and test vertical win
        Rules rules2 = new Rules();
        rules2.placeMark(3, 7, 2);
        rules2.placeMark(4, 7, 2);
        rules2.placeMark(5, 7, 2);
        rules2.placeMark(6, 7, 2);
        
        // Check if player 2 wins with a 5-in-a-row vertically
        assertTrue(rules2.checkWinCondition(7, 7, 2));
    }
}