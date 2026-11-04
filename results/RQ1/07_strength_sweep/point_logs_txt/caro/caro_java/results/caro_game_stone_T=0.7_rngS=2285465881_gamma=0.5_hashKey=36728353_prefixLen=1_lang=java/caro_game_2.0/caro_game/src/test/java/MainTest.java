/**
 * Test class for the Caro game main entry point and basic functionality.
 * This test verifies the runtime wiring and a small core rule.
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
        // Test that we can create a Main instance and start the game
        Main main = new Main();
        assertNotNull(main);
        
        // Since startGame() currently just prints to console, 
        // we're mainly testing that it doesn't throw exceptions
        assertDoesNotThrow(() -> {
            // We can't easily test the actual startGame behavior without
            // modifying the Game class to allow for better testability,
            // but we can verify the structure works
            Game game = new Game();
            assertNotNull(game);
        });
    }

    /**
     * Tests a small core rule: validating a move on the board.
     * This ensures the Rules class works correctly for basic validation.
     */
    @Test
    public void testCoreRuleMoveValidation() {
        // Create a Rules instance
        Rules rules = new Rules();
        assertNotNull(rules);
        
        // Test valid move on an empty board
        assertTrue(rules.isValidMove(7, 7), "Move (7,7) should be valid on an empty board");
        
        // Test invalid move - coordinates outside board
        assertFalse(rules.isValidMove(-1, 5), "Move (-1,5) should be invalid due to negative row");
        assertFalse(rules.isValidMove(15, 5), "Move (15,5) should be invalid due to out-of-bounds row");
        assertFalse(rules.isValidMove(5, -1), "Move (5,-1) should be invalid due to negative column");
        assertFalse(rules.isValidMove(5, 15), "Move (5,15) should be invalid due to out-of-bounds column");
        
        // Test valid move followed by invalid move (occupied position)
        rules.makeMove(7, 7, 1); // Player 1 makes a move
        assertFalse(rules.isValidMove(7, 7), "Move (7,7) should be invalid after being occupied");
        
        // Test another valid move on different location
        assertTrue(rules.isValidMove(8, 8), "Move (8,8) should be valid on an empty board");
    }
}