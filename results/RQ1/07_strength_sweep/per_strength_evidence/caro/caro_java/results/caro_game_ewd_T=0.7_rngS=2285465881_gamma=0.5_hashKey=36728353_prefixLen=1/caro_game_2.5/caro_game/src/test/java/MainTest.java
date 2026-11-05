/**
 * Test class for the Caro game main entry point.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.Test;
import static org.junit.Assert.*;

public class MainTest {

    /**
     * Tests that the main application can be initialized and run without exceptions.
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainApplicationInitialization() {
        // Since Main.main() is static and doesn't throw exceptions in this simple implementation,
        // we can verify that the application can be started without issues
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main application should start without exceptions: " + e.getMessage());
        }
    }

    /**
     * Tests the basic functionality of the Rules class to ensure core game rules work.
     * Specifically tests the isValidMove method with valid and invalid inputs.
     */
    @Test
    public void testRulesValidMove() {
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue("Valid move in center should be accepted", 
                   rules.isValidMove(9, 9, 'X'));
        
        // Test valid move on edge
        assertTrue("Valid move on edge should be accepted", 
                   rules.isValidMove(0, 0, 'O'));
        
        // Test invalid move - coordinates out of bounds
        assertFalse("Move outside board should be rejected", 
                    rules.isValidMove(-1, 5, 'X'));
        assertFalse("Move outside board should be rejected", 
                    rules.isValidMove(5, 20, 'O'));
        
        // Test invalid move - position already occupied
        rules.updateBoard(5, 5, 'X');
        assertFalse("Occupied position should be rejected", 
                    rules.isValidMove(5, 5, 'O'));
        
        // Test invalid move - invalid player symbol
        assertFalse("Invalid player symbol should be rejected", 
                    rules.isValidMove(10, 10, 'Z'));
    }
}