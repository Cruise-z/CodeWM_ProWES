/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main class can be instantiated and main method runs without exception
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test one small core rule: validate that a move is valid when the position
     * is within bounds and the cell is empty.
     */
    @Test
    public void testValidMove() {
        // Create a game instance to access the rules
        Game game = new Game();
        
        // Access the rules directly to test move validation
        Rules rules = game.getRules(); // This would require adding a getter in Game class
        
        // Test a valid move at position (7,7) which should be valid
        assertTrue(rules.isValidMove(7, 7), "A move at position (7,7) should be valid");
        
        // Test another valid move at position (0,0) which should also be valid
        assertTrue(rules.isValidMove(0, 0), "A move at position (0,0) should be valid");
        
        // Test a valid move at the maximum boundary (14,14)
        assertTrue(rules.isValidMove(14, 14), "A move at position (14,14) should be valid");
    }
}