import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Call the entry point
        Main.main(new String[0]);
        // No assertion needed as it should simply return without exception
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: Create a new game instance with size 10
        Main.CaroGame game = new Main.CaroGame(10);

        // Calls: Play nine interleaved moves to achieve a horizontal win for 'X'
        assertTrue(game.play(0, 0));  // X
        assertTrue(game.play(1, 0));  // O
        assertTrue(game.play(0, 1));  // X
        assertTrue(game.play(1, 1));  // O
        assertTrue(game.play(0, 2));  // X
        assertTrue(game.play(1, 2));  // O
        assertTrue(game.play(0, 3));  // X
        assertTrue(game.play(1, 3));  // O
        assertTrue(game.play(0, 4));  // X

        // Expected: 'X' wins, isDraw is false, history size is 9, and cells 0,0 to 0,4 are 'X'
        assertEquals(Character.valueOf('X'), game.getWinner());
        assertFalse(game.isDraw());
        assertEquals(9, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertEquals('X', game.getCell(0, 1));
        assertEquals('X', game.getCell(0, 2));
        assertEquals('X', game.getCell(0, 3));
        assertEquals('X', game.getCell(0, 4));
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Fixture: Create a new game instance with size 3
        Main.CaroGame game = new Main.CaroGame(3);

        // Calls: Make two moves, the second one to an already occupied cell
        assertTrue(game.play(0, 0));  // First move by 'X' should be successful
        assertFalse(game.play(0, 0)); // Second move by 'O' to the same cell should be invalid

        // Expected: Current player remains 'O', history size remains 1, and cell 0,0 is 'X'
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner()); // No winner yet
    }
}