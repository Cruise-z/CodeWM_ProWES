/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main class can be instantiated and the game can be started.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create an instance of the main class
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game should be initialized");
        
        // Verify that we can call startGame without exceptions
        assertDoesNotThrow(() -> main.game.startGame(), "startGame should not throw exceptions");
    }

    /**
     * Test the basic functionality of the Rules class.
     * This verifies one small core rule: move validation.
     */
    @Test
    public void testRulesMoveValidation() {
        // Create an instance of the Rules class
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) by player 1 is valid
        assertTrue(rules.isValidMove(0, 0, 1), "Move at (0,0) should be valid for player 1");
        
        // Test that a move at position (0,0) by player 2 is also valid (first move)
        assertTrue(rules.isValidMove(0, 0, 2), "Move at (0,0) should be valid for player 2");
        
        // Test that a move at an invalid position (negative row) is invalid
        assertFalse(rules.isValidMove(-1, 0, 1), "Move at (-1,0) should be invalid");
        
        // Test that a move at an invalid position (out of bounds) is invalid
        assertFalse(rules.isValidMove(20, 0, 1), "Move at (20,0) should be invalid");
        
        // Test that a move at an occupied position is invalid
        rules.updateBoard(0, 0, 1); // Occupy position (0,0) with player 1
        assertFalse(rules.isValidMove(0, 0, 2), "Move at (0,0) should be invalid when occupied");
    }

    /**
     * Test the win condition checking functionality.
     * This verifies another core rule: win condition detection.
     */
    @Test
    public void testRulesWinCondition() {
        // Create an instance of the Rules class
        Rules rules = new Rules();
        
        // Place 5 consecutive stones for player 1 in a horizontal line
        rules.updateBoard(0, 0, 1);
        rules.updateBoard(0, 1, 1);
        rules.updateBoard(0, 2, 1);
        rules.updateBoard(0, 3, 1);
        rules.updateBoard(0, 4, 1);
        
        // Check if player 1 has won at the last move position (0,4)
        assertTrue(rules.checkWinCondition(0, 4, 1), "Player 1 should have won with 5 horizontal stones");
        
        // Reset the board
        rules = new Rules();
        
        // Place 5 consecutive stones for player 2 in a vertical line
        rules.updateBoard(0, 0, 2);
        rules.updateBoard(1, 0, 2);
        rules.updateBoard(2, 0, 2);
        rules.updateBoard(3, 0, 2);
        rules.updateBoard(4, 0, 2);
        
        // Check if player 2 has won at the last move position (4,0)
        assertTrue(rules.checkWinCondition(4, 0, 2), "Player 2 should have won with 5 vertical stones");
    }
}