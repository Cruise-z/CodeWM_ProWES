/**
 * Test class for the Caro game main entry point.
 * This test verifies the basic runtime wiring and one small core rule.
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
        // Test that Main can be instantiated
        Main main = new Main();
        assertNotNull(main, "Main instance should not be null");
        
        // Test that Game can be instantiated through Main
        main.game = new Game();
        assertNotNull(main.game, "Game instance should not be null");
        
        // Test that players are properly initialized
        assertNotNull(main.game.player1, "Player 1 should not be null");
        assertNotNull(main.game.player2, "Player 2 should not be null");
        
        // Test that rules are properly initialized
        assertNotNull(main.game.rules, "Rules instance should not be null");
        
        // Test that player names are correctly set
        assertEquals("Player 1", main.game.player1.getName(), "Player 1 name should be 'Player 1'");
        assertEquals("Player 2", main.game.player2.getName(), "Player 2 name should be 'Player 2'");
    }

    /**
     * Tests one small core rule by verifying that the game rules correctly validate moves
     * and detect win conditions on a simple board setup.
     */
    @Test
    public void testOneSmallCoreRule() {
        // Create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Test move validation with valid move
        boolean isValid = game.rules.isValidMove(7, 7, "X");
        assertTrue(isValid, "Valid move should be accepted");
        
        // Test move validation with invalid move (out of bounds)
        isValid = game.rules.isValidMove(15, 7, "X");
        assertFalse(isValid, "Move outside board should be rejected");
        
        // Test move validation with invalid move (occupied cell)
        game.rules.placeStone(7, 7, "X");
        isValid = game.rules.isValidMove(7, 7, "O");
        assertFalse(isValid, "Move on occupied cell should be rejected");
        
        // Test win condition detection with a simple horizontal win
        // Place four stones horizontally
        game.rules.placeStone(7, 6, "X");
        game.rules.placeStone(7, 5, "X");
        game.rules.placeStone(7, 4, "X");
        game.rules.placeStone(7, 3, "X");
        
        // Check if player X wins with the fifth stone
        boolean hasWon = game.rules.checkWinCondition(7, 2, "X");
        assertTrue(hasWon, "Player X should win with five consecutive stones horizontally");
    }
}