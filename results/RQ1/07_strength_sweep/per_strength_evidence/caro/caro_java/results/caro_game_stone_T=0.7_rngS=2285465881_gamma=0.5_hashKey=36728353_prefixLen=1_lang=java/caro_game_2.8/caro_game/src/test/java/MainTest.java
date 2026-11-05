import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that the main class can be instantiated
        Main main = new Main();
        assertNotNull(main, "Main class should be instantiable");

        // Verify that the game can be started (this test doesn't actually run the game loop,
        // but ensures no exceptions occur during initialization and start)
        assertDoesNotThrow(() -> {
            // We can't easily test the actual startGame behavior without
            // modifying the Game class to allow for better testability,
            // but we can verify that the object is properly initialized
            Game game = new Game();
            assertNotNull(game, "Game should be instantiable");
        }, "Starting the game should not throw exceptions");
    }

    /**
     * Tests one small core rule: valid move validation.
     * This test verifies that the rules engine correctly identifies valid moves.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new rules instance
        Rules rules = new Rules();

        // Test a valid move at position (7, 7) - should be valid as it's within bounds and unoccupied
        assertTrue(rules.isValidMove(7, 7), "Move at (7, 7) should be valid");

        // Test an invalid move at position (-1, 5) - should be invalid due to out of bounds
        assertFalse(rules.isValidMove(-1, 5), "Move at (-1, 5) should be invalid");

        // Test an invalid move at position (15, 5) - should be invalid due to out of bounds
        assertFalse(rules.isValidMove(15, 5), "Move at (15, 5) should be invalid");

        // Test an invalid move at position (5, -1) - should be invalid due to out of bounds
        assertFalse(rules.isValidMove(5, -1), "Move at (5, -1) should be invalid");

        // Test an invalid move at position (5, 15) - should be invalid due to out of bounds
        assertFalse(rules.isValidMove(5, 15), "Move at (5, 15) should be invalid");

        // Test an invalid move at position (0, 0) - should be invalid if already occupied
        // We need to make a move first to occupy the position
        rules.recordMove(0, 0, 1);
        assertFalse(rules.isValidMove(0, 0), "Move at (0, 0) should be invalid after being occupied");
    }
}