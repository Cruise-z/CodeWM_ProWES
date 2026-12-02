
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

    // A05 | Main.CaroGame | public boolean play(int row, int col)
    // A06 | Main.CaroGame | public Character getWinner()
    // A07 | Main.CaroGame | public boolean isDraw()
    // A09 | Main.CaroGame | public int getHistorySize()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        // Interleaving moves to form a horizontal win for 'X' at row 0, columns 0-4
        Assertions.assertTrue(game.play(0, 0), "play(0,0) should return true");
        Assertions.assertTrue(game.play(1, 0), "play(1,0) should return true");
        Assertions.assertTrue(game.play(0, 1), "play(0,1) should return true");
        Assertions.assertTrue(game.play(1, 1), "play(1,1) should return true");
        Assertions.assertTrue(game.play(0, 2), "play(0,2) should return true");
        Assertions.assertTrue(game.play(1, 2), "play(1,2) should return true");
        Assertions.assertTrue(game.play(0, 3), "play(0,3) should return true");
        Assertions.assertTrue(game.play(1, 3), "play(1,3) should return true");
        Assertions.assertTrue(game.play(0, 4), "play(0,4) should return true");

        // Verify winner and state after the winning move
        Assertions.assertEquals(Character.valueOf('X'), game.getWinner(), "Winner should be 'X'");
        Assertions.assertFalse(game.isDraw(), "Game should not be a draw");
        Assertions.assertEquals(9, game.getHistorySize(), "History size should be 9");

        // Verify cells in the winning row
        for (int i = 0; i <= 4; i++) {
            Assertions.assertEquals('X', game.getCell(0, i), "Cell (0," + i + ") should contain 'X'");
        }
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col)
    // A04 | Main.CaroGame | public char getCurrentPlayer()
    // A09 | Main.CaroGame | public int getHistorySize()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A06 | Main.CaroGame | public Character getWinner()
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);

        // Play first move at (0,0) which should be valid for 'X'
        Assertions.assertTrue(game.play(0, 0), "play(0,0) should return true");

        // Attempt to play the same move again, which should be invalid
        Assertions.assertFalse(game.play(0, 0), "Second play(0,0) should return false");

        // Verify state after the invalid move
        Assertions.assertEquals('O', game.getCurrentPlayer(), "Current player should remain 'O'");
        Assertions.assertEquals(1, game.getHistorySize(), "History size should remain 1");
        Assertions.assertEquals('X', game.getCell(0, 0), "Cell (0,0) should still contain 'X'");
        Assertions.assertNull(game.getWinner(), "Winner should remain null");
    }
}