/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main entry point can be invoked without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainEntryPoint() {
        // Simply invoke the main method to ensure no exceptions occur
        // This test ensures the runtime bootstrap works correctly
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic game flow initialization.
     * This verifies that the Game class can be instantiated and started.
     */
    @Test
    public void testGameInitialization() {
        Game game = new Game();
        assertNotNull(game);
    }

    /**
     * Test that players can be created successfully.
     * This verifies the Player class functionality.
     */
    @Test
    public void testPlayerCreation() {
        Player player1 = new Player(1);
        Player player2 = new Player(2);
        
        assertNotNull(player1);
        assertNotNull(player2);
    }

    /**
     * Test the basic rule validation for a valid move.
     * This verifies the core rule implementation in Rules class.
     */
    @Test
    public void testValidMoveRule() {
        Rules rules = new Rules();
        
        // Test a valid move at position (0,0) for player 1
        assertTrue(rules.isValidMove(0, 0, 1));
        
        // Make the move
        rules.makeMove(0, 0, 1);
        
        // Test that the same position is now invalid for player 2
        assertFalse(rules.isValidMove(0, 0, 2));
    }

    /**
     * Test win condition checking for a horizontal line of 5 stones.
     * This verifies the core win condition logic.
     */
    @Test
    public void testHorizontalWinCondition() {
        Rules rules = new Rules();
        
        // Place 5 stones horizontally for player 1
        for (int i = 0; i < 5; i++) {
            rules.makeMove(0, i, 1);
        }
        
        // Check if player 1 has won at the last placed position
        assertTrue(rules.checkWinCondition(0, 4, 1));
    }
}