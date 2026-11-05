/**
 * Test class for the Caro game main functionality.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main method can be called
     * without exceptions and the game starts and ends properly.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // This test ensures that the main method can be executed
        // without throwing any exceptions and that the game flows correctly
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: valid move validation.
     * Ensures that the rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0,0)
        assertTrue(rules.isValidMove(0, 0, "X"), 
            "Move at (0,0) with player X should be valid");
        
        // Test another valid move at position (1,1)  
        assertTrue(rules.isValidMove(1, 1, "O"),
            "Move at (1,1) with player O should be valid");
        
        // Test an invalid move - position out of bounds
        assertFalse(rules.isValidMove(3, 3, "X"),
            "Move at (3,3) should be invalid due to out of bounds");
        
        // Test an invalid move - position already occupied
        rules.recordMove(0, 0, "X");
        assertFalse(rules.isValidMove(0, 0, "O"),
            "Move at (0,0) should be invalid because it's already occupied");
        
        // Test an invalid player symbol
        assertFalse(rules.isValidMove(0, 1, "Z"),
            "Move with invalid player symbol 'Z' should be invalid");
    }
}