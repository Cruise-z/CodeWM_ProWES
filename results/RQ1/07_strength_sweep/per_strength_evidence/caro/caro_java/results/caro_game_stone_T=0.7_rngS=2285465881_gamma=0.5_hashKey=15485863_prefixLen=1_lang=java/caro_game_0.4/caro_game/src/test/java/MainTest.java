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
        
        // Verify player numbers are set correctly
        assertEquals(1, player1.getClass().getDeclaredFields()[0].getInt(player1));
        assertEquals(2, player2.getClass().getDeclaredFields()[0].getInt(player2));
    }

    /**
     * Test basic rule validation for a valid move.
     * This verifies the Rules class can validate moves correctly.
     */
    @Test
    public void testValidMoveValidation() {
        Rules rules = new Rules();
        
        // Test a valid move at position (0,0) for player 1
        assertTrue(rules.isValidMove(0, 0, 1));
        
        // Test another valid move at position (18,18) for player 2
        assertTrue(rules.isValidMove(18, 18, 2));
    }

    /**
     * Test rule validation for an invalid move (out of bounds).
     * This verifies the Rules class properly rejects invalid moves.
     */
    @Test
    public void testInvalidMoveOutOfBounds() {
        Rules rules = new Rules();
        
        // Test an invalid move outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0, 1));
        assertFalse(rules.isValidMove(0, -1, 1));
        assertFalse(rules.isValidMove(19, 0, 1));
        assertFalse(rules.isValidMove(0, 19, 1));
    }

    /**
     * Test rule validation for an invalid move (occupied position).
     * This verifies the Rules class properly rejects moves on occupied positions.
     */
    @Test
    public void testInvalidMoveOccupiedPosition() {
        Rules rules = new Rules();
        
        // Make a move first to occupy a position
        rules.makeMove(5, 5, 1);
        
        // Try to make another move on the same position
        assertFalse(rules.isValidMove(5, 5, 2));
    }

    /**
     * Test win condition checking for a horizontal line.
     * This verifies the Rules class can detect wins correctly.
     */
    @Test
    public void testHorizontalWinCondition() {
        Rules rules = new Rules();
        
        // Place 5 consecutive stones horizontally for player 1
        for (int i = 0; i < 5; i++) {
            rules.makeMove(5, i, 1);
        }
        
        // Check if player 1 has won at position (5,4)
        assertTrue(rules.checkWinCondition(5, 4, 1));
    }

    /**
     * Test win condition checking for a vertical line.
     * This verifies the Rules class can detect wins correctly.
     */
    @Test
    public void testVerticalWinCondition() {
        Rules rules = new Rules();
        
        // Place 5 consecutive stones vertically for player 2
        for (int i = 0; i < 5; i++) {
            rules.makeMove(i, 5, 2);
        }
        
        // Check if player 2 has won at position (4,5)
        assertTrue(rules.checkWinCondition(4, 5, 2));
    }
}