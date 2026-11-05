/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies the basic runtime wiring and one small core rule.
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
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main);
        
        // Since startGame and endGame don't throw exceptions in current implementation,
        // we just verify they can be called
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: checking that a valid move is correctly validated
     * on an empty board.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a game instance
        Game game = new Game();
        
        // Access the rules engine directly for testing
        Rules rules = game.getRules();
        
        // Test that a move at position (0,0) is valid on an empty board
        assertTrue(rules.isValidMove(0, 0), 
            "A move at position (0,0) should be valid on an empty board");
        
        // Test that a move at position (1,1) is valid on an empty board
        assertTrue(rules.isValidMove(1, 1), 
            "A move at position (1,1) should be valid on an empty board");
        
        // Test that a move at position (2,2) is valid on an empty board
        assertTrue(rules.isValidMove(2, 2), 
            "A move at position (2,2) should be valid on an empty board");
    }
}