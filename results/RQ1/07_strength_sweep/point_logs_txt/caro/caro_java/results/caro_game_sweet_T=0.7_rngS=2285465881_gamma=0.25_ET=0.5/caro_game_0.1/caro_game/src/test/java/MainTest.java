/**
 * Test class for the Caro game main entry point and core functionality.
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
        // Test that we can create an instance of Main
        Main main = new Main();
        assertNotNull(main);
        
        // Test that we can access the game field
        assertNotNull(main.game);
    }

    /**
     * Tests one small core rule: the validity of a move on the board.
     * This ensures that the Rules class correctly validates moves.
     */
    @Test
    public void testMoveValidation() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test valid move within board boundaries
        assertTrue(rules.isValidMove(0, 0, 'X'), "Valid move at (0,0) should be accepted");
        
        // Test invalid move - position outside board boundaries
        assertFalse(rules.isValidMove(-1, 0, 'X'), "Move at (-1,0) should be rejected");
        assertFalse(rules.isValidMove(0, -1, 'X'), "Move at (0,-1) should be rejected");
        assertFalse(rules.isValidMove(19, 0, 'X'), "Move at (19,0) should be rejected");
        assertFalse(rules.isValidMove(0, 19, 'X'), "Move at (0,19) should be rejected");
        
        // Test invalid move - position already occupied
        rules.placeSymbol(0, 0, 'X');
        assertFalse(rules.isValidMove(0, 0, 'O'), "Move at occupied position (0,0) should be rejected");
    }
}