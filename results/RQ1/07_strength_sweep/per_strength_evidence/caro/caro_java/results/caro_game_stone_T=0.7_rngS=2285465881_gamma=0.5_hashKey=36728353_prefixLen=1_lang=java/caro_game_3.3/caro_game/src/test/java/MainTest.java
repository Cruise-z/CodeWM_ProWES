/**
 * Test class for the Caro game main application.
 * This class verifies the basic runtime wiring and core game rules.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring of the Caro game.
     * Ensures that the main class can be instantiated and the game can be started.
     */
    @Test
    public void testRuntimeWiring() {
        // Test that the main class can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Test that the game instance is properly initialized
        Game game = main.game;
        assertNotNull(game);
    }

    /**
     * Tests a small core rule of the Caro game.
     * Specifically tests the validation of moves on the board.
     */
    @Test
    public void testMoveValidation() {
        // Create a new game instance
        Game game = new Game();
        
        // Access the rules engine directly to test move validation
        Rules rules = game.getRules(); // This requires adding a getter in Game class
        
        // Test valid move within board boundaries
        assertTrue(rules.isValidMove(7, 7), "Valid move at center should be accepted");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 5), "Move at negative row should be rejected");
        assertFalse(rules.isValidMove(5, 15), "Move at out-of-bounds column should be rejected");
        
        // Test move on occupied position (should fail)
        rules.placeStone(7, 7, 1); // Place a stone at center
        assertFalse(rules.isValidMove(7, 7), "Move at occupied position should be rejected");
    }
}