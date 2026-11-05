/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests a small core rule: the validity of moves on the game board.
     * This test ensures that moves within bounds and on empty positions are valid,
     * while moves outside bounds or on occupied positions are invalid.
     */
    @Test
    public void testMoveValidity() {
        // Create a new game instance to test rules
        Game game = new Game();
        
        // Test valid moves (within bounds and on empty position)
        assertTrue(game.getRules().isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(game.getRules().isValidMove(7, 7), "Move at (7,7) should be valid");
        assertTrue(game.getRules().isValidMove(14, 14), "Move at (14,14) should be valid");
        
        // Make a move to occupy a position
        game.getRules().makeMove(0, 0, 1);
        
        // Test invalid moves (outside bounds)
        assertFalse(game.getRules().isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(game.getRules().isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(game.getRules().isValidMove(15, 0), "Move at (15,0) should be invalid");
        assertFalse(game.getRules().isValidMove(0, 15), "Move at (0,15) should be invalid");
        
        // Test invalid moves (on occupied position)
        assertFalse(game.getRules().isValidMove(0, 0), "Move at (0,0) should be invalid after being occupied");
    }
}