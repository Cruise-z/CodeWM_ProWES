/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main class can be instantiated and the game can be started.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameStartAndEnd() {
        // Create an instance of Main which should initialize and start the game
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game);
        
        // Verify that the game has the expected players and rules
        assertNotNull(main.game.player1);
        assertNotNull(main.game.player2);
        assertNotNull(main.game.rules);
    }

    /**
     * Test the basic functionality of the Rules class.
     * This verifies one small core rule: valid move validation.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a rules instance with a small board for testing
        Rules rules = new Rules(5);
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(2, 2, 'X'), 
            "A move in the center of the board should be valid");
        
        // Test valid move on the edge of the board
        assertTrue(rules.isValidMove(0, 0, 'O'), 
            "A move on the edge of the board should be valid");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(-1, 2, 'X'), 
            "A move with negative row index should be invalid");
        assertFalse(rules.isValidMove(5, 2, 'X'), 
            "A move beyond board size should be invalid");
        assertFalse(rules.isValidMove(2, -1, 'X'), 
            "A move with negative column index should be invalid");
        assertFalse(rules.isValidMove(2, 5, 'X'), 
            "A move beyond board width should be invalid");
        
        // Test invalid move - position already occupied
        rules.placeSymbol(1, 1, 'X');
        assertFalse(rules.isValidMove(1, 1, 'O'), 
            "A move on an occupied position should be invalid");
        
        // Test invalid move - invalid player symbol
        assertFalse(rules.isValidMove(2, 2, 'Z'), 
            "A move with invalid player symbol should be invalid");
    }
}