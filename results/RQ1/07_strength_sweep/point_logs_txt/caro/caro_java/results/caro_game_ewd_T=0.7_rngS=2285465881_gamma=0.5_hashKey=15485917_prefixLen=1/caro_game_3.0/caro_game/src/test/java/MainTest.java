/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Since startGame and endGame are currently stubs, we just verify 
            // they don't throw exceptions when called
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: checking that the game board is properly initialized
     * with empty spaces when a Rules object is created.
     */
    @Test
    public void testBoardInitialization() {
        // Create a Rules instance which should initialize the board
        Rules rules = new Rules();
        
        // Get the board state
        char[][] board = rules.getBoard();
        
        // Verify board dimensions
        assertEquals(3, board.length, "Board should have 3 rows");
        assertEquals(3, board[0].length, "Board should have 3 columns");
        
        // Verify all positions are initially empty
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                assertEquals(' ', board[i][j], "Board position [" + i + "][" + j + "] should be empty initially");
            }
        }
    }
}