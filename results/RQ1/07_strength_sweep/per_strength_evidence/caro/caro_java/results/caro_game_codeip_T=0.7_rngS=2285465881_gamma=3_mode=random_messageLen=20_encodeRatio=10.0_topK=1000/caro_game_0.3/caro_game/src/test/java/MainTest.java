/**
 * Test class for the Caro game main entry point.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Test that we can create a Main instance
        Main main = new Main();
        assertNotNull(main);
        
        // Test that the game can be started and ended
        // Note: This test doesn't actually execute the full game logic,
        // but ensures the basic wiring works
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the Rules class.
     * Specifically tests that an empty board position is valid.
     */
    @Test
    public void testOneSmallCoreRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) is valid on an empty board
        assertTrue(rules.isValidMove(0, 0), 
            "Move at position (0,0) should be valid on an empty board");
        
        // Test that a move at a negative position is invalid
        assertFalse(rules.isValidMove(-1, 0), 
            "Move at negative position should be invalid");
        
        // Test that a move at a position beyond board size is invalid
        assertFalse(rules.isValidMove(20, 0), 
            "Move beyond board size should be invalid");
        
        // Test that a move at an occupied position is invalid
        rules.recordMove(0, 0, 'X');
        assertFalse(rules.isValidMove(0, 0), 
            "Move at occupied position should be invalid");
    }
}