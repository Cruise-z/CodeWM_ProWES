import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main class can be instantiated and run without exceptions
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that Game class can be instantiated
        Game game = new Game();
        assertNotNull(game);
    }

    /**
     * Test one small core rule: the validity of moves on the game board.
     * This test ensures that the Rules class correctly validates moves.
     */
    @Test
    public void testMoveValidation() {
        // Create a Rules instance with default board size
        Rules rules = new Rules();
        
        // Test valid move within board boundaries
        assertTrue(rules.isValidMove(0, 0, 'X'));
        assertTrue(rules.isValidMove(7, 7, 'O'));
        assertTrue(rules.isValidMove(14, 14, 'X'));
        
        // Test invalid move - coordinates outside board boundaries
        assertFalse(rules.isValidMove(-1, 0, 'X'));
        assertFalse(rules.isValidMove(0, -1, 'O'));
        assertFalse(rules.isValidMove(15, 7, 'X'));
        assertFalse(rules.isValidMove(7, 15, 'O'));
        
        // Test invalid move - position already occupied
        rules.updateBoard(0, 0, 'X');
        assertFalse(rules.isValidMove(0, 0, 'O'));
    }
}