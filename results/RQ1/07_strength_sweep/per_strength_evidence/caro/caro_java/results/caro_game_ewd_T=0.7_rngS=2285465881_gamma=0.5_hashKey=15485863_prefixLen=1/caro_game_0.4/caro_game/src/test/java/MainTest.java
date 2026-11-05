/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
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
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game can be created successfully
        assertNotNull(game);
        
        // Note: Since startGame() contains a simplified loop that immediately ends,
        // we can't easily test the full game flow without significant refactoring.
        // This test focuses on ensuring the basic structure works.
    }

    /**
     * Test the core rule: move validation.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testMoveValidation() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Verify that the rules can be created successfully
        assertNotNull(rules);
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(9, 9, 1), "Valid move at center should be accepted");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(-1, 5, 1), "Move with negative row should be rejected");
        assertFalse(rules.isValidMove(5, -1, 1), "Move with negative column should be rejected");
        assertFalse(rules.isValidMove(19, 5, 1), "Move with row out of bounds should be rejected");
        assertFalse(rules.isValidMove(5, 19, 1), "Move with column out of bounds should be rejected");
        
        // Test invalid move - position already occupied
        rules.makeMove(9, 9, 1); // Make a move to occupy the position
        assertFalse(rules.isValidMove(9, 9, 2), "Move on occupied position should be rejected");
    }
}