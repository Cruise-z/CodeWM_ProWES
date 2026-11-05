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
            // Since startGame and endGame are currently stubs, we just verify 
            // they don't throw exceptions when called
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: checking that the game rules correctly identify
     * a valid move in an empty cell.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new game instance to test the rules
        Game game = new Game();
        
        // Get the rules instance from the game
        Rules rules = game.getRules(); // This method needs to be added to Game class
        
        // Test that a move in an empty cell is valid
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid in an empty board");
        
        // Make the move
        Player player1 = game.getPlayer1();
        assertTrue(rules.makeMove(0, 0, player1), "Move should be successful");
        
        // Test that a move in the same cell is now invalid
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being taken");
    }
}