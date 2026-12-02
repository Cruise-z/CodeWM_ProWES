
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    // A01 | Main | public static void main(String[] args) | Starts and returns without IO or GUI; may run a no-op demonstration; leaves no persistent global state.
    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // Since the main method is a no-op, we only assert that no exceptions are thrown.
        Assertions.assertTrue(true, "Main.main should run without exceptions");
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col).
    // A03 | Main.CaroGame | public int getSize()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A09 | Main.CaroGame | public int getHistorySize()
    // A07 | Main.CaroGame | public boolean isDraw()
    // A06 | Main.CaroGame | public Character getWinner()
    // A04 | Main.CaroGame | public char getCurrentPlayer()
    // A10 | Main.CaroGame | public void reset()

    // Test a horizontal win with five 'X' pieces in a row on a 10x10 board
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        // Interleaving moves between 'X' and 'O'
        Assertions.assertTrue(game.play(0, 0), "Play at (0,0) for X");
        Assertions.assertTrue(game.play(1, 0), "Play at (1,0) for O");
        Assertions.assertTrue(game.play(0, 1), "Play at (0,1) for X");
        Assertions.assertTrue(game.play(1, 1), "Play at (1,1) for O");
        Assertions.assertTrue(game.play(0, 2), "Play at (0,2) for X");
        Assertions.assertTrue(game.play(1, 2), "Play at (1,2) for O");
        Assertions.assertTrue(game.play(0, 3), "Play at (0,3) for X");
        Assertions.assertTrue(game.play(1, 3), "Play at (1,3) for O");
        Assertions.assertTrue(game.play(0, 4), "Play at (0,4) for X");

        // Verify winner and state after the winning move
        Assertions.assertEquals(Character.valueOf('X'), game.getWinner(), "Winner should be X");
        Assertions.assertFalse(game.isDraw(), "Game should not be a draw");
        Assertions.assertEquals(9, game.getHistorySize(), "History size should be 9");
        Assertions.assertEquals('X', game.getCell(0, 0), "Cell (0,0) should contain X");
        Assertions.assertEquals('X', game.getCell(0, 1), "Cell (0,1) should contain X");
        Assertions.assertEquals('X', game.getCell(0, 2), "Cell (0,2) should contain X");
        Assertions.assertEquals('X', game.getCell(0, 3), "Cell (0,3) should contain X");
        Assertions.assertEquals('X', game.getCell(0, 4), "Cell (0,4) should contain X");
        Assertions.assertEquals('X', game.getCurrentPlayer(), "Current player should remain X after win");
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col)
    // A03 | Main.CaroGame | public int getSize()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A09 | Main.CaroGame | public int getHistorySize()
    // A07 | Main.CaroGame | public boolean isDraw()
    // A06 | Main.CaroGame | public Character getWinner()
    // A04 | Main.CaroGame | public char getCurrentPlayer()
    // A10 | Main.CaroGame | public void reset()

    // Test invalid move invariance (second move to an occupied cell returns false; state unchanged except first move effects)
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);

        // First valid move
        Assertions.assertTrue(game.play(0, 0), "First play at (0,0) for X");
        Assertions.assertEquals(1, game.getHistorySize(), "History size should be 1 after first move");

        // Second invalid move to the same cell
        Assertions.assertFalse(game.play(0, 0), "Second play at (0,0) for O should fail");
        Assertions.assertEquals(1, game.getHistorySize(), "History size should remain 1 after second invalid move");

        // Verify state after the invalid move
        Assertions.assertEquals('X', game.getCell(0, 0), "Cell (0,0) should still contain X");
        Assertions.assertEquals('O', game.getCurrentPlayer(), "Current player should now be O");
        Assertions.assertNull(game.getWinner(), "There should be no winner yet");
        Assertions.assertFalse(game.isDraw(), "Game should not be a draw yet");
    }
}