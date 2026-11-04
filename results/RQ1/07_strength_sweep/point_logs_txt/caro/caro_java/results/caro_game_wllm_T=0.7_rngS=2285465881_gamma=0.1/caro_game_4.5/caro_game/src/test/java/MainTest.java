import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the Caro game protocol.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main class can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that Game can be created through Main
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
     * Test one small core rule: move validation.
     * This test ensures that the Rules.isValidMove method works correctly
     * for valid and invalid moves.
     */
    @Test
    public void testMoveValidationRule() {
        Rules rules = new Rules();
        
        // Test valid move within board boundaries
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(7, 7), "Move at (7,7) should be valid");
        assertTrue(rules.isValidMove(14, 14), "Move at (14,14) should be valid");
        
        // Test invalid moves outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
        
        // Test invalid move on occupied cell
        // First, place a stone at (5,5)
        rules.placeStone(5, 5, 'X');
        assertFalse(rules.isValidMove(5, 5), "Move at (5,5) should be invalid after placement");
    }
}