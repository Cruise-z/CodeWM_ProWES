
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    // A01 | Main | public static void main(String[] args) | Starts and returns without IO or GUI; may run a no-op demonstration; leaves no persistent global state.
    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // Since the main method is a no-op, we only assert that no exceptions are thrown.
        Assertions.assertTrue(true, "main() should run successfully without exceptions.");
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col)
    // A06 | Main.CaroGame | public Character getWinner()
    // A07 | Main.CaroGame | public boolean isDraw()
    // A09 | Main.CaroGame | public int getHistorySize()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // Test a horizontal win by placing five 'X' marks in a row.
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        // Interleaving moves between two players to reach a horizontal win by 'X'
        Assertions.assertTrue(game.play(0, 0), "play(0, 0) should succeed.");
        Assertions.assertTrue(game.play(1, 0), "play(1, 0) should succeed.");
        Assertions.assertTrue(game.play(0, 1), "play(0, 1) should succeed.");
        Assertions.assertTrue(game.play(1, 1), "play(1, 1) should succeed.");
        Assertions.assertTrue(game.play(0, 2), "play(0, 2) should succeed.");
        Assertions.assertTrue(game.play(1, 2), "play(1, 2) should succeed.");
        Assertions.assertTrue(game.play(0, 3), "play(0, 3) should succeed.");
        Assertions.assertTrue(game.play(1, 3), "play(1, 3) should succeed.");
        Assertions.assertTrue(game.play(0, 4), "play(0, 4) should succeed.");

        // Verifying game state after the winning move
        Assertions.assertEquals(Character.valueOf('X'), game.getWinner(), "Winner should be 'X'.");
        Assertions.assertFalse(game.isDraw(), "Game should not be a draw.");
        Assertions.assertEquals(9, game.getHistorySize(), "History size should be 9.");
        Assertions.assertEquals('X', game.getCell(0, 0), "Cell (0,0) should contain 'X'.");
        Assertions.assertEquals('X', game.getCell(0, 1), "Cell (0,1) should contain 'X'.");
        Assertions.assertEquals('X', game.getCell(0, 2), "Cell (0,2) should contain 'X'.");
        Assertions.assertEquals('X', game.getCell(0, 3), "Cell (0,3) should contain 'X'.");
        Assertions.assertEquals('X', game.getCell(0, 4), "Cell (0,4) should contain 'X'.");
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col)
    // A04 | Main.CaroGame | public char getCurrentPlayer()
    // A09 | Main.CaroGame | public int getHistorySize()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A06 | Main.CaroGame | public Character getWinner()
    // Test attempting an invalid move by placing a second mark on the same cell.
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);

        // Initial moves where the second move is invalid
        Assertions.assertTrue(game.play(0, 0), "play(0, 0) should succeed.");
        Assertions.assertFalse(game.play(0, 0), "play(0, 0) on an occupied cell should fail.");
        
        // Verifying game state after the invalid move
        Assertions.assertEquals('O', game.getCurrentPlayer(), "Current player should now be 'O' after first valid move.");
        Assertions.assertEquals(1, game.getHistorySize(), "History size should remain 1.");
        Assertions.assertEquals('X', game.getCell(0, 0), "Cell (0,0) should still contain 'X'.");
        Assertions.assertNull(game.getWinner(), "There should be no winner yet.");
    }
}