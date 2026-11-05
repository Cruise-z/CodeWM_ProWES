/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Verifies that the main game flow can be initialized and executed.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Create an instance of the main class
        Main main = new Main();
        
        // Verify that we can instantiate the main class without exceptions
        assertNotNull(main, "Main class should be instantiable");
        
        // Since the actual game logic is in the Game class,
        // we verify that we can create a Game instance
        Game game = new Game();
        assertNotNull(game, "Game class should be instantiable");
        
        // Verify that players can be created
        Player player1 = new Player("Player 1");
        Player player2 = new Player("Player 2");
        assertNotNull(player1, "Player 1 should be instantiable");
        assertNotNull(player2, "Player 2 should be instantiable");
        
        // Verify that rules can be created
        Rules rules = new Rules();
        assertNotNull(rules, "Rules class should be instantiable");
    }

    /**
     * Tests one small core rule: validating a move on the board.
     * This verifies the basic functionality of the Rules class.
     */
    @Test
    public void testOneSmallCoreRule() {
        // Create an instance of the Rules class
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7, 'X'), 
                   "Valid move in the center of the board should be accepted");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(-1, 7, 'X'), 
                    "Move with negative row coordinate should be rejected");
        
        assertFalse(rules.isValidMove(7, 15, 'X'), 
                    "Move with column beyond board size should be rejected");
        
        // Test invalid move - occupied position
        rules.placeSymbol(7, 7, 'X'); // Place a symbol
        assertFalse(rules.isValidMove(7, 7, 'O'), 
                    "Move on occupied position should be rejected");
        
        // Test valid move after clearing a position
        rules.getBoard()[7][7] = ' '; // Clear the position manually
        assertTrue(rules.isValidMove(7, 7, 'O'), 
                   "Valid move after clearing position should be accepted");
    }
}