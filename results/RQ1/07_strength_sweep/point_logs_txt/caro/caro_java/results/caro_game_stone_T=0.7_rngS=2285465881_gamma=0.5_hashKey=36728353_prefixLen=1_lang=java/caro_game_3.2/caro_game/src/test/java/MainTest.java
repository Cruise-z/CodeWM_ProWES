/**
 * Test class for the Caro game protocol.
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
        // Ensure that the Main class can be instantiated
        Main main = new Main();
        assertNotNull(main, "Main instance should not be null");
        
        // Ensure that the Game instance is properly initialized
        // Note: We cannot directly access the private field, but we can verify
        // that the startGame method runs without throwing an exception
        assertDoesNotThrow(() -> {
            // We create a new Game instance here to avoid potential side effects
            // from the existing main.game field
            Game game = new Game();
            game.startGame();
        }, "Starting the game should not throw any exceptions");
    }

    /**
     * Tests one small core rule: validating that a move is valid when it's within
     * board boundaries and the position is empty.
     */
    @Test
    public void testValidMove() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (7, 7) - within bounds and empty
        assertTrue(rules.isValidMove(7, 7), 
            "Move at (7, 7) should be valid as it's within bounds and the position is empty");
        
        // Test another valid move at position (0, 0) - corner case
        assertTrue(rules.isValidMove(0, 0),
            "Move at (0, 0) should be valid as it's within bounds and the position is empty");
        
        // Test yet another valid move at position (14, 14) - opposite corner
        assertTrue(rules.isValidMove(14, 14),
            "Move at (14, 14) should be valid as it's within bounds and the position is empty");
    }

    /**
     * Tests that a move is invalid when it's outside the board boundaries.
     */
    @Test
    public void testInvalidMoveOutOfBounds() {
        Rules rules = new Rules();
        
        // Test move outside upper boundary
        assertFalse(rules.isValidMove(-1, 7), 
            "Move at (-1, 7) should be invalid due to out-of-bounds");
        
        // Test move outside lower boundary
        assertFalse(rules.isValidMove(15, 7), 
            "Move at (15, 7) should be invalid due to out-of-bounds");
        
        // Test move outside left boundary
        assertFalse(rules.isValidMove(7, -1), 
            "Move at (7, -1) should be invalid due to out-of-bounds");
        
        // Test move outside right boundary
        assertFalse(rules.isValidMove(7, 15), 
            "Move at (7, 15) should be invalid due to out-of-bounds");
    }

    /**
     * Tests that a move is invalid when the position is already occupied.
     */
    @Test
    public void testInvalidMoveOccupied() {
        Rules rules = new Rules();
        
        // Place a stone at position (7, 7) for player 1
        rules.placeStone(7, 7, 1);
        
        // Try to make a move at the same position - should be invalid
        assertFalse(rules.isValidMove(7, 7),
            "Move at (7, 7) should be invalid as the position is already occupied");
    }
}