/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the main application can be initialized and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply ensure that the main method can be called without throwing exceptions
        // This test focuses on the wiring of the application components
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests a basic core rule: valid moves are accepted and invalid moves are rejected.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testValidMoveRule() {
        // Create a game instance to test the rules
        Game game = new Game();
        
        // Get the rules engine from the game
        Rules rules = game.getRules();
        
        // Test that a move in an empty cell is valid
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid when cell is empty");
        
        // Make a move at (0,0) 
        rules.makeMove(0, 0, 'X');
        
        // Test that a move at the same cell is now invalid
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being taken");
        
        // Test that a move outside the board is invalid
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Move at (3,0) should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Move at (0,3) should be invalid");
    }
}