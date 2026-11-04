/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game);
        
        // Verify that the game can be started and ended without throwing exceptions
        assertDoesNotThrow(() -> {
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Test one small core rule: the validity of moves on the game board.
     * This test ensures that the Rules class correctly validates moves.
     */
    @Test
    public void testMoveValidation() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test valid move within board boundaries
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
        
        // Test invalid move on occupied position
        rules.placePiece(0, 0); // Place a piece at (0,0)
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after placement");
    }
}