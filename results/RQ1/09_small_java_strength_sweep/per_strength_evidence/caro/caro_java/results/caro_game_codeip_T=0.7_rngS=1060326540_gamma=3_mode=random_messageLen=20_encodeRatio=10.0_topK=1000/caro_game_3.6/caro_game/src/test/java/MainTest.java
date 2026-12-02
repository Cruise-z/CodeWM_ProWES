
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
    // Test a horizontal win with five 'X' marks in a row.
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        // Play sequence for nine interleaved legal moves leading to a horizontal win for 'X' at row 0, cols 0-4.
        Assertions.assertTrue(game.play(0, 0), "play(0,0) should succeed");
        Assertions.assertTrue(game.play(1, 0), "play(1,0) should succeed");
        Assertions.assertTrue(game.play(0, 1), "play(0,1) should succeed");
        Assertions.assertTrue(game.play(1, 1), "play(1,1) should succeed");
        Assertions.assertTrue(game.play(0, 2), "play(0,2) should succeed");
        Assertions.assertTrue(game.play(1, 2), "play(1,2) should succeed");
        Assertions.assertTrue(game.play(0, 3), "play(0,3) should succeed");
        Assertions.assertTrue(game.play(1, 3), "play(1,3) should succeed");
        Assertions.assertTrue(game.play(0, 4), "play(0,4) should succeed");

        // Verify winning state and related attributes.
        Assertions.assertEquals(Character.valueOf('X'), game.getWinner(), "Winner should be 'X'");
        Assertions.assertFalse(game.isDraw(), "Game should not be a draw");
        Assertions.assertEquals(9, game.getHistorySize(), "History size should be 9");

        // Verify correct placement of 'X' marks.
        for (int i = 0; i <= 4; i++) {
            Assertions.assertEquals('X', game.getCell(0, i), "getCell(0," + i + ") should be 'X'");
        }
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col)
    // A04 | Main.CaroGame | public char getCurrentPlayer()
    // A09 | Main.CaroGame | public int getHistorySize()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A06 | Main.CaroGame | public Character getWinner()
    // Test invalid move invariance where a second play to an occupied cell does nothing.
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);

        // Play the first move at (0,0) which should succeed.
        Assertions.assertTrue(game.play(0, 0), "play(0,0) should succeed");
        // Attempt to play the second move at the same position (0,0) which should fail.
        Assertions.assertFalse(game.play(0, 0), "play(0,0) should fail on second attempt");

        // Verify state after the second invalid move.
        Assertions.assertEquals('X', game.getCell(0, 0), "getCell(0,0) should remain 'X'");
        Assertions.assertEquals(1, game.getHistorySize(), "History size should remain 1");
        Assertions.assertEquals(Main.CaroGame.PLAYER_O, game.getCurrentPlayer(), "Current player should toggle to 'O'");
        Assertions.assertNull(game.getWinner(), "Winner should remain null");
    }
}