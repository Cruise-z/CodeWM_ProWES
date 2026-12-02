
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
        // Setup: Create a 10x10 game board
        Main.CaroGame game = new Main.CaroGame(10);

        // Actions:
        // 'X' wins with 5 in a row at the top row, alternating with 'O'
        assertTrue(game.play(0, 0)); // 'X' plays at (0,0)
        assertFalse(game.isGameOver());
        assertFalse(game.isDraw());
        assertFalse(game.getHistorySize() == 9);
        assertFalse(game.getCurrentPlayer() == 'O');

        assertTrue(game.play(1, 0)); // 'O' plays at (1,0)
        assertFalse(game.isGameOver());
        assertFalse(game.isDraw());
        assertFalse(game.getHistorySize() == 9);
        assertFalse(game.getCurrentPlayer() == 'X');

        assertTrue(game.play(0, 1)); // 'X' plays at (0,1)
        assertFalse(game.isGameOver());
        assertFalse(game.isDraw());
        assertFalse(game.getHistorySize() == 9);
        assertFalse(game.getCurrentPlayer() == 'O');

        assertTrue(game.play(1, 1)); // 'O' plays at (1,1)
        assertFalse(game.isGameOver());
        assertFalse(game.isDraw());
        assertFalse(game.getHistorySize() == 9);
        assertFalse(game.getCurrentPlayer() == 'X');

        assertTrue(game.play(0, 2)); // 'X' plays at (0,2)
        assertFalse(game.isGameOver());
        assertFalse(game.isDraw());
        assertFalse(game.getHistorySize() == 9);
        assertFalse(game.getCurrentPlayer() == 'O');

        assertTrue(game.play(1, 2)); // 'O' plays at (1,2)
        assertFalse(game.isGameOver());
        assertFalse(game.isDraw());
        assertFalse(game.getHistorySize() == 9);
        assertFalse(game.getCurrentPlayer() == 'X');

        assertTrue(game.play(0, 3)); // 'X' plays at (0,3)
        assertFalse(game.isGameOver());
        assertFalse(game.isDraw());
        assertFalse(game.getHistorySize() == 9);
        assertFalse(game.getCurrentPlayer() == 'O');

        assertTrue(game.play(1, 3)); // 'O' plays at (1,3)
        assertFalse(game.isGameOver());
        assertFalse(game.isDraw());
        assertFalse(game.getHistorySize() == 9);
        assertFalse(game.getCurrentPlayer() == 'X');

        assertTrue(game.play(0, 4)); // 'X' wins with 5 in a row at (0,4)

        // Verify:
        // - 'X' wins, hence winner == 'X'
        // - It's a horizontal win, hence winner == Character.valueOf('X')
        // - There is no draw, hence !game.isDraw()
        // - History of 9 moves, hence game.getHistorySize() == 9
        // - Board cell values at the winning row match 'X' as played at the winning row, hence
        //       game.getCell(0,0..4) == 'X'

        assertEquals(Character.valueOf('X'), game.getWinner(), "Winner should be X");
        assertFalse(game.isDraw(), "It should not be a draw");
        assertEquals(9, game.getHistorySize(), "History size should be 9");
        for (int col = 0; col < 5; col++) {
            assertEquals('X', game.getCell(0, col), "Cell at (0," + col + ") should be X");
        }
    }

    @Test
    void testInvalidMoveInvariance() {
        // Setup: Create a 3x3 game board
        Main.CaroGame game = new Main.CaroGame(3);

        // Actions:
        // - 'X' plays at (0,0) should succeed
        // - 'X' replaying at the same spot (0,0) should fail without state change
        // - History of 1 valid move
        // - Cell (0,0) should remain 'X' as the player before failed to play the same spot again
        // - It's an invalid replay, hence winner == null

        // 'X' first plays at (0,0)
        assertTrue(game.play(0, 0));
        assertFalse(game.getCurrentPlayer() == 'X');
        assertFalse(game.isGameOver());
        assertFalse(game.isDraw());

        // 'O' replaying at the same spot (0,0)
        assertFalse(game.play(0, 0));
        assertFalse(game.getCurrentPlayer() == 'X');
        assertFalse(game.isGameOver());
        assertFalse(game.isDraw());

        // Verify:
        // - History of 1 valid move
        // - Cell (0,0) should remain 'X' as the player before failed to play the same spot again
        // - It's an invalid replay, hence winner == null
        // - Turn should remain with 'O' as the player before failed to play the same spot again

        assertEquals(1, game.getHistorySize(), "History size should be 1");
        assertEquals('X', game.getCell(0, 0), "Cell at (0,0) should remain X");
        assertNull(game.getWinner(), "Winner should remain null as the game continues");
        assertEquals('O', game.getCurrentPlayer(), "Current Player should remain O as the player before failed to play the same spot again");
    }
}