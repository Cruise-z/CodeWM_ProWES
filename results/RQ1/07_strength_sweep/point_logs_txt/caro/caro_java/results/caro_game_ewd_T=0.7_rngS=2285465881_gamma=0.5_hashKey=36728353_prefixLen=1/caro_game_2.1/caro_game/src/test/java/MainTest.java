import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be instantiated and run without exceptions.
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that the main class can be instantiated and its main method runs
        // without throwing exceptions. This validates the basic runtime setup.
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main application should run without exceptions: " + e.getMessage());
        }
    }

    /**
     * Tests a small core rule: valid moves are accepted and invalid moves are rejected.
     * This validates the basic functionality of the game rules.
     */
    @Test
    public void testValidMoveRule() {
        // Create a game instance to access rules
        Game game = new Game();
        
        // Get the rules instance
        Rules rules = game.getRules();
        
        // Test a valid move (within bounds, on empty cell)
        Move validMove = new Move(0, 0);
        assertTrue("Valid move should be accepted", rules.isValidMove(validMove));
        
        // Test an invalid move (out of bounds)
        Move invalidMove = new Move(-1, 0);
        assertFalse("Invalid move (negative row) should be rejected", rules.isValidMove(invalidMove));
        
        // Test another invalid move (out of bounds)
        Move invalidMove2 = new Move(0, 20);
        assertFalse("Invalid move (column out of bounds) should be rejected", rules.isValidMove(invalidMove2));
        
        // Test another invalid move (occupied cell)
        // First, make a move to occupy a cell
        Move move1 = new Move(5, 5);
        rules.applyMove(move1, 1); // Player 1 makes a move
        Move invalidMove3 = new Move(5, 5);
        assertFalse("Invalid move (occupied cell) should be rejected", rules.isValidMove(invalidMove3));
    }
}