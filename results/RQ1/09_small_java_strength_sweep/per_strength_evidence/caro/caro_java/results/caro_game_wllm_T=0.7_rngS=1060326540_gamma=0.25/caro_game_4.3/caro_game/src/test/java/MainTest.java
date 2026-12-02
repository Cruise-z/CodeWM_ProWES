
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // Call the main method and expect no exceptions
        Main.main(new String[0]);
    }

    @Test
    void testRowWinHorizontally() {
        // Setup: Create a 10x10 caro game board
        Main.CaroGame game = new Main.CaroGame(10);

        // Actions:
        // 'X' plays at (0,0)
        assertTrue(game.play(0, 0));
        // 'O' plays at (1,0)
        assertTrue(game.play(1, 0));
        // 'X' plays at (0,1)
        assertTrue(game.play(0, 1));
        // 'O' plays at (1,1)
        assertTrue(game.play(1, 1));
        // 'X' plays at (0,2)
        assertTrue(game.play(0, 2));
        // 'O' plays at (1,2)
        assertTrue(game.play(1, 2));
        // 'X' plays at (0,3)
        assertTrue(game.play(0, 3));
        // 'O' plays at (1,3)
        assertTrue(game.play(1, 3));
        // 'X' wins with 5 in a row at (0,0..4)
        assertTrue(game.play(0, 4));

        // Verify:
        // Current winner is 'X'
        assertEquals(Character.valueOf('X'), game.getWinner());
        // It's not a draw
        assertFalse(game.isDraw());
        // History size is 9 moves
        assertEquals(9, game.getHistorySize());
        // Check the winning cells on row 0 from column 0 to 4
        for (int col = 0; col < 5; col++) {
            assertEquals('X', game.getCell(0, col));
        }
    }

    @Test
    void testInvalidMoveInvariance() {
        // Setup: Create a 3x3 caro game board
        Main.CaroGame game = new Main.CaroGame(3);

        // Actions:
        // 'X' first moves at (0,0)
        assertTrue(game.play(0, 0));
        // 'O' attempts invalid second move at the already filled (0,0)
        assertFalse(game.play(0, 0));

        // Verify:
        // Current player should remain 'O'
        assertEquals('O', game.getCurrentPlayer());
        // History size should remain 1 as the invalid move didn't go through
        assertEquals(1, game.getHistorySize());
        // Check that the board has an 'X' mark at the filled cell
        assertEquals('X', game.getCell(0, 0));
        // No winner yet
        assertNull(game.getWinner());
    }
}