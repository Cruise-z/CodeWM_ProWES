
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
    // A06 | Main.CaroGame | public Character getWinner()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A04 | Main.CaroGame | public char getCurrentPlayer()
    // A10 | Main.CaroGame | public void reset()

    // Test a horizontal win with X on a 10x10 board
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);
        Assertions.assertTrue(game.play(0, 0), "play should succeed");
        Assertions.assertTrue(game.play(1, 0), "play should succeed");
        Assertions.assertTrue(game.play(0, 1), "play should succeed");
        Assertions.assertTrue(game.play(1, 1), "play should succeed");
        Assertions.assertTrue(game.play(0, 2), "play should succeed");
        Assertions.assertTrue(game.play(1, 2), "play should succeed");
        Assertions.assertTrue(game.play(0, 3), "play should succeed");
        Assertions.assertTrue(game.play(1, 3), "play should succeed");
        Assertions.assertTrue(game.play(0, 4), "play should succeed");

        Assertions.assertEquals(Character.valueOf('X'), game.getWinner(), "Winner should be X");
        Assertions.assertFalse(game.isDraw(), "Game should not be a draw");
        Assertions.assertEquals(9, game.getHistorySize(), "History size should be 9");
        Assertions.assertEquals('X', game.getCell(0, 0), "Cell (0,0) should contain X");
        Assertions.assertEquals('X', game.getCell(0, 1), "Cell (0,1) should contain X");
        Assertions.assertEquals('X', game.getCell(0, 2), "Cell (0,2) should contain X");
        Assertions.assertEquals('X', game.getCell(0, 3), "Cell (0,3) should contain X");
        Assertions.assertEquals('X', game.getCell(0, 4), "Cell (0,4) should contain X");
        Assertions.assertEquals('O', game.getCurrentPlayer(), "Current player should remain O after terminal move");

        // Reset game and verify state reset
        game.reset();
        Assertions.assertEquals(null, game.getWinner(), "Winner should be null after reset");
        Assertions.assertFalse(game.isDraw(), "Game should not be a draw after reset");
        Assertions.assertEquals(0, game.getHistorySize(), "History size should be 0 after reset");
        Assertions.assertEquals(' ', game.getCell(0, 0), "Cell (0,0) should be empty after reset");
        Assertions.assertEquals(' ', game.getCell(0, 1), "Cell (0,1) should be empty after reset");
        Assertions.assertEquals(' ', game.getCell(0, 2), "Cell (0,2) should be empty after reset");
        Assertions.assertEquals(' ', game.getCell(0, 3), "Cell (0,3) should be empty after reset");
        Assertions.assertEquals(' ', game.getCell(0, 4), "Cell (0,4) should be empty after reset");
        Assertions.assertEquals('X', game.getCurrentPlayer(), "Current player should be X after reset");
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col).
    // A03 | Main.CaroGame | public int getSize()
    // A09 | Main.CaroGame | public int getHistorySize()
    // A07 | Main.CaroGame | public boolean isDraw()
    // A06 | Main.CaroGame | public Character getWinner()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A04 | Main.CaroGame | public char getCurrentPlayer()
    // A10 | Main.CaroGame | public void reset()

    // Test invalid move invariance on a 3x3 board
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);

        // First play should succeed
        Assertions.assertTrue(game.play(0, 0), "First play should succeed");
        Assertions.assertEquals(1, game.getHistorySize(), "History size should be 1 after first valid move");

        // Second play to the same cell should fail
        Assertions.assertFalse(game.play(0, 0), "Second play to the same cell should fail");
        Assertions.assertEquals(1, game.getHistorySize(), "History size should remain 1 after second invalid move");

        // Verify state after the invalid move
        Assertions.assertEquals('X', game.getCell(0, 0), "Cell (0,0) should contain X");
        Assertions.assertEquals('O', game.getCurrentPlayer(), "Current player should toggle to O after first valid move");
        Assertions.assertEquals(null, game.getWinner(), "Winner should still be null");
        Assertions.assertFalse(game.isDraw(), "Game should still not be a draw");
    }
}