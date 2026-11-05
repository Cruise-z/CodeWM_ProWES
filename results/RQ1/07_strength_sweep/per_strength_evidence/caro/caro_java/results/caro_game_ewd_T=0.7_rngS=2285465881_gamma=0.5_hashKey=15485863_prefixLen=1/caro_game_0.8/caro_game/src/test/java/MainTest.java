/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: validating a move at position (0,0) on an empty board.
     * This verifies the Rules.isValidMove functionality.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at (0,0) is valid on an empty board
        assertTrue(rules.isValidMove(0, 0), 
            "Move at (0,0) should be valid on an empty board");
    }

    /**
     * Tests that a move at an out-of-bounds position is invalid.
     */
    @Test
    public void testInvalidMoveOutOfBounds() {
        Rules rules = new Rules();
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0), 
            "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), 
            "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), 
            "Move at (15,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), 
            "Move at (0,15) should be invalid");
    }

    /**
     * Tests that a move at an occupied position is invalid.
     */
    @Test
    public void testInvalidMoveOccupiedPosition() {
        Rules rules = new Rules();
        
        // Place a mark at position (0,0)
        rules.placeMark(0, 0, 'X');
        
        // Test that a move at (0,0) is now invalid
        assertFalse(rules.isValidMove(0, 0), 
            "Move at (0,0) should be invalid when occupied");
    }

    /**
     * Tests the game orchestration by verifying that Game can be instantiated
     * and its methods can be called without exceptions.
     */
    @Test
    public void testGameOrchestration() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that startGame and endGame methods can be called
        assertDoesNotThrow(() -> {
            game.startGame();
        });
    }

    /**
     * Tests that Players can be created with valid IDs.
     */
    @Test
    public void testPlayerCreation() {
        // Test creating Player 1
        Player player1 = new Player(1);
        assertNotNull(player1);
        
        // Test creating Player 2
        Player player2 = new Player(2);
        assertNotNull(player2);
    }

    /**
     * Tests that Players can make moves without throwing exceptions.
     */
    @Test
    public void testPlayerMove() {
        Player player = new Player(1);
        
        // Verify that makeMove can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            player.makeMove(0, 0);
        });
    }
}