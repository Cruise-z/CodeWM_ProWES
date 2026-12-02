
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    // A01 | Main | public static void main(String[] args) | Starts and returns without IO or GUI; may run a no-op demonstration; leaves no persistent global state.
    @Test
    public void testMainEntrypoint() {
        // Call main with no arguments
        Main.main(new String[0]);
        // Since the method is a no-op, we only assert it runs without throwing an exception
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col).
    // A06 | Main.CaroGame | public Character getWinner() | Returns Character.valueOf('X') or Character.valueOf('O') if a winner exists, otherwise null.
    // A07 | Main.CaroGame | public boolean isDraw() | Returns true if the board is full and there is no winner; otherwise false.
    // A08 | Main.CaroGame | public char getCell(int row, int col) | Returns the cell content at (row,col): 'X', 'O', or ' ' (space).
    // A09 | Main.CaroGame | public int getHistorySize() | Returns the count of successful moves applied since the last reset.
    @Test
    public void testRowWinHorizontally() {
        // Fixture
        Main.CaroGame game = new Main.CaroGame(10);

        // Actions: Play 9 interleaved legal moves to form a horizontal row win for 'X' at row 0, columns 0-4
        Assertions.assertTrue(game.play(0, 0));
        Assertions.assertTrue(game.play(1, 0));
        Assertions.assertTrue(game.play(0, 1));
        Assertions.assertTrue(game.play(1, 1));
        Assertions.assertTrue(game.play(0, 2));
        Assertions.assertTrue(game.play(1, 2));
        Assertions.assertTrue(game.play(0, 3));
        Assertions.assertTrue(game.play(1, 3));
        Assertions.assertTrue(game.play(0, 4));

        // Expected: getWinner() == Character.valueOf('X'), isDraw() == false, getHistorySize() == 9
        Assertions.assertEquals(Character.valueOf('X'), game.getWinner());
        Assertions.assertFalse(game.isDraw());
        Assertions.assertEquals(9, game.getHistorySize());

        // Additional checks for cell states
        for (int i = 0; i <= 4; i++) {
            Assertions.assertEquals('X', game.getCell(0, i));
        }
        for (int i = 5; i <= 9; i++) {
            Assertions.assertEquals(Main.CaroGame.EMPTY, game.getCell(0, i));
        }
        for (int i = 1; i <= 9; i++) {
            for (int j = 0; j <= 9; j++) {
                Assertions.assertEquals(Main.CaroGame.EMPTY, game.getCell(i, j));
            }
        }
        // Current player should remain 'X' after terminal win state
        Assertions.assertEquals('X', game.getCurrentPlayer());
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col).
    // A04 | Main.CaroGame | public char getCurrentPlayer() | Returns 'X' or 'O' indicating the next player to act while the game is not terminal. After a terminal move, remains the mover (no toggle).
    // A09 | Main.CaroGame | public int getHistorySize() | Returns the count of successful moves applied since the last reset.
    // A08 | Main.CaroGame | public char getCell(int row, int col) | Returns the cell content at (row,col): 'X', 'O', or ' ' (space).
    // A06 | Main.CaroGame | public Character getWinner() | Returns Character.valueOf('X') or Character.valueOf('O') if a winner exists, otherwise null.
    @Test
    public void testInvalidMoveInvariance() {
        // Fixture
        Main.CaroGame game = new Main.CaroGame(3);

        // Actions: Play the same cell twice (0,0) and verify invariance properties
        Assertions.assertTrue(game.play(0, 0));
        Assertions.assertFalse(game.play(0, 0));

        // Expected: getCurrentPlayer() == 'O', getHistorySize() == 1, getCell(0,0) == 'X', winner == null
        Assertions.assertEquals('O', game.getCurrentPlayer());
        Assertions.assertEquals(1, game.getHistorySize());
        Assertions.assertEquals('X', game.getCell(0, 0));
        Assertions.assertNull(game.getWinner());
    }
}