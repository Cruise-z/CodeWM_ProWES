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
            assertNotNull(main);
        });
        
        // Verify that Game can be instantiated and methods can be called
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game);
            game.startGame();
            game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * This ensures that the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testOneSmallCoreRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at a valid position (0,0) is valid when the cell is empty
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid when cell is empty");
        
        // Place a symbol at (0,0) to make it occupied
        rules.placeSymbol(0, 0, 'X');
        
        // Test that a move at the same position (0,0) is now invalid because it's occupied
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid when cell is occupied");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid due to out-of-bounds");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid due to out-of-bounds");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid due to out-of-bounds");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid due to out-of-bounds");
    }
}