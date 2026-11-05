/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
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
     * This ensures that the Rules class correctly validates moves according to game rules.
     */
    @Test
    public void testOneSmallCoreRule() {
        // Create a new Rules instance to test
        Rules rules = new Rules();
        
        // Test that initial board positions are valid
        assertTrue(rules.isValidMove(0, 0), "Initial position (0,0) should be valid");
        assertTrue(rules.isValidMove(1, 1), "Initial position (1,1) should be valid");
        assertTrue(rules.isValidMove(2, 2), "Initial position (2,2) should be valid");
        
        // Make a move at position (1, 1) 
        assertTrue(rules.makeMove(1, 1, 'X'), "Move at (1,1) should succeed");
        
        // Test that the same position is now invalid after being taken
        assertFalse(rules.isValidMove(1, 1), "Position (1,1) should be invalid after move");
        
        // Test boundary conditions
        assertFalse(rules.isValidMove(-1, 0), "Negative row index should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Negative column index should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Row index exceeding board size should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Column index exceeding board size should be invalid");
    }
}