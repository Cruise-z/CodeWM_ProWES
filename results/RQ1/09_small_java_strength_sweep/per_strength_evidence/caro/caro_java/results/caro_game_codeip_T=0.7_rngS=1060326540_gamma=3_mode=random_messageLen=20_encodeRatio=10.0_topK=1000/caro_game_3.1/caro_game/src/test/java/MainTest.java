
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    // A01 | Main | public static void main(String[] args) | Starts and returns without IO or GUI; may run a no-op demonstration; leaves no persistent global state.
    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // Since the main method is a no-op, we just assert that no exceptions are thrown.
        Assertions.assertTrue(true, "Main.main should run without exceptions");
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col).
    // A03 | Main.CaroGame | public int getSize()
    // A09 | Main.CaroGame | public int getHistorySize()
    // A07 | Main.CaroGame | public boolean isDraw()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A06 | Main.CaroGame | public Character getWinner()
    // A04 | Main.CaroGame | public char getCurrentPlayer()
    // A10 | Main.CaroGame | public void reset()

    // Test a horizontal win with X on a 10x10 board
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        // Interleave moves between X and O to form a horizontal win with X
        Assertions.assertTrue(game.play(0, 0));
        Assertions.assertTrue(game.play(1, 0));
        Assertions.assertTrue(game.play(0, 1));
        Assertions.assertTrue(game.play(1, 1));
        Assertions.assertTrue(game.play(0, 2));
        Assertions.assertTrue(game.play(1, 2));
        Assertions.assertTrue(game.play(0, 3));
        Assertions.assertTrue(game.play(1, 3));
        Assertions.assertTrue(game.play(0, 4)); // Win move for X

        // Verify the state after the winning move
        Assertions.assertEquals(Character.valueOf('X'), game.getWinner());
        Assertions.assertFalse(game.isDraw());
        Assertions.assertEquals(9, game.getHistorySize());

        // Verify cells in the winning row are set to 'X'
        for (int col = 0; col < 5; col++) {
            Assertions.assertEquals('X', game.getCell(0, col));
        }
        // Current player should remain 'X' after the win
        Assertions.assertEquals('X', game.getCurrentPlayer());
    }

    // Test invalid move invariance: attempting to play in an already filled cell
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);

        // Place an X in cell (0,0) and verify move is successful
        Assertions.assertTrue(game.play(0, 0));
        Assertions.assertEquals(1, game.getHistorySize());

        // Attempt to play in cell (0,0) again with O; move should fail
        Assertions.assertFalse(game.play(0, 0));
        Assertions.assertEquals(1, game.getHistorySize());

        // Verify that the state remains unchanged after the invalid move
        Assertions.assertEquals('X', game.getCell(0, 0));
        Assertions.assertEquals('O', game.getCurrentPlayer()); // Player remains 'O'
        Assertions.assertNull(game.getWinner());
    }
}