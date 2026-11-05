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
     * Tests one small core rule: checking that the initial board state is empty
     * and that a valid move can be made.
     */
    @Test
    public void testInitialBoardStateAndValidMove() {
        // Create a new Rules instance to test the initial board state
        Rules rules = new Rules();
        
        // Verify initial board is empty
        char[][] board = rules.getBoard();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                assertEquals(' ', board[i][j], "Initial board should be empty");
            }
        }
        
        // Verify that a move at (0,0) is valid before placing a symbol
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid initially");
        
        // Make a move and verify it's recorded correctly
        rules.makeMove(0, 0, 'X');
        assertEquals('X', board[0][0], "Move should be placed correctly on the board");
        
        // Verify that the same position is no longer valid after the move
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should no longer be valid after being taken");
    }
}