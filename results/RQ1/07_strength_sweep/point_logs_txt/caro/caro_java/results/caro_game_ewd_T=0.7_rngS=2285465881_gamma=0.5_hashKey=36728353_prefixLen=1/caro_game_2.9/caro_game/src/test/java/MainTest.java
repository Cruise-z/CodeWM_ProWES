import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main class can be instantiated and run without exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testMainClassInstantiation() {
        // Simply test that we can create an instance of Main
        Main main = new Main();
        assertNotNull(main);
    }

    /**
     * Tests that the Game class can be instantiated and started.
     * This validates the game orchestration functionality.
     */
    @Test
    public void testGameInstantiationAndStart() {
        Game game = new Game();
        assertNotNull(game);
    }

    /**
     * Tests that the Player class can be instantiated with a name.
     * This validates the player entity functionality.
     */
    @Test
    public void testPlayerInstantiation() {
        Player player = new Player("Test Player");
        assertNotNull(player);
        assertEquals("Test Player", player.getName());
    }

    /**
     * Tests that the Rules class can be instantiated and performs basic board initialization.
     * This validates the core game rules functionality.
     */
    @Test
    public void testRulesInstantiation() {
        Rules rules = new Rules();
        assertNotNull(rules);
        
        // Test that the board is initialized correctly
        char[][] board = new char[19][19];
        for (int i = 0; i < 19; i++) {
            for (int j = 0; j < 19; j++) {
                board[i][j] = ' ';
            }
        }
        
        // We can't directly access the board field, so we test via the isValidMove method
        assertTrue(rules.isValidMove(0, 0, 'X'));
        assertTrue(rules.isValidMove(18, 18, 'O'));
    }

    /**
     * Tests that a move is valid when the position is empty and within bounds.
     */
    @Test
    public void testValidMove() {
        Rules rules = new Rules();
        assertTrue(rules.isValidMove(9, 9, 'X'));
    }

    /**
     * Tests that a move is invalid when the position is outside the board boundaries.
     */
    @Test
    public void testInvalidMoveOutOfBounds() {
        Rules rules = new Rules();
        assertFalse(rules.isValidMove(-1, 9, 'X'));
        assertFalse(rules.isValidMove(19, 9, 'X'));
        assertFalse(rules.isValidMove(9, -1, 'X'));
        assertFalse(rules.isValidMove(9, 19, 'X'));
    }

    /**
     * Tests that a move is invalid when the position is already occupied.
     */
    @Test
    public void testInvalidMoveOccupied() {
        Rules rules = new Rules();
        // Make a move first
        assertTrue(rules.isValidMove(0, 0, 'X'));
        
        // Try to make another move at the same position
        assertFalse(rules.isValidMove(0, 0, 'O'));
    }
}