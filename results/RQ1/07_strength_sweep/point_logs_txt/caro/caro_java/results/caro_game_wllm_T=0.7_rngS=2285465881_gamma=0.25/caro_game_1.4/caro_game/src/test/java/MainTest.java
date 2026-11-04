/**
 * Test class for the Caro game main components.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main class can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that Game instance can be created
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that Players can be created
        Player player1 = new Player("Player 1");
        Player player2 = new Player("Player 2");
        assertNotNull(player1);
        assertNotNull(player2);
        
        // Verify that Rules can be created
        Rules rules = new Rules();
        assertNotNull(rules);
    }

    /**
     * Tests one small core rule: checking if a move is valid.
     * This test ensures that the Rules class correctly validates moves
     * on an empty board.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        Rules rules = new Rules();
        
        // Test a move on an empty board position
        boolean isValid = rules.isValidMove(7, 7);
        assertTrue(isValid, "A move on an empty board position should be valid");
        
        // Test a move outside board boundaries
        boolean isInvalid = rules.isValidMove(-1, 5);
        assertFalse(isInvalid, "A move outside board boundaries should be invalid");
        
        // Test another move outside board boundaries
        boolean isInvalid2 = rules.isValidMove(15, 5);
        assertFalse(isInvalid2, "A move outside board boundaries should be invalid");
        
        // Test a move on an occupied position
        rules.placeMove(7, 7); // Place a move
        boolean isInvalid3 = rules.isValidMove(7, 7); // Try to place again
        assertFalse(isInvalid3, "A move on an occupied position should be invalid");
    }
}