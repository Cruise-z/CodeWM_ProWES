/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Verify that Main class can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * This ensures that the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testRulesValidMove() {
        // Create a Rules instance with default board size
        Rules rules = new Rules();
        
        // Test valid move within board boundaries
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        
        // Test valid move at another position
        assertTrue(rules.isValidMove(7, 7), "Move at (7,7) should be valid");
        
        // Test invalid move - out of board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
        
        // Test invalid move - cell already occupied
        rules.placeSymbol('X', 0, 0);
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being occupied");
    }
}