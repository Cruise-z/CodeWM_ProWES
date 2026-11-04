/**
 * Test class for the Caro game main functionality.
 * This test verifies basic runtime wiring and one small core rule.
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
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game);
        
        // Verify that the game can be started and ended
        assertDoesNotThrow(() -> {
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: checking that the game board is properly initialized
     * with empty spaces at the start of the game.
     */
    @Test
    public void testBoardInitialization() {
        // Create a Rules instance to access the board
        Rules rules = new Rules();
        
        // Verify that the board is initialized with empty spaces
        char[][] board = rules.getBoardForTesting(); // This method needs to be added to Rules.java
        
        // Check that all positions are initially empty
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                assertEquals(' ', board[i][j], 
                    "Board position [" + i + "][" + j + "] should be empty at initialization");
            }
        }
    }
}