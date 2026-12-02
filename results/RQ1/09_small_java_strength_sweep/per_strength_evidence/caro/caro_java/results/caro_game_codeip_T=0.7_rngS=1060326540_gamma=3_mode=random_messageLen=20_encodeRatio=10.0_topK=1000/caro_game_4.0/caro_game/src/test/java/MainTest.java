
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
    // A03 | Main.CaroGame | public int getSize()
    // A09 | Main.CaroGame | public int getHistorySize()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A07 | Main.CaroGame | public boolean isDraw()
    // A06 | Main.CaroGame | public Character getWinner()
    // A04 | Main.CaroGame | public char getCurrentPlayer()
    // A10 | Main.CaroGame | public void reset()
    // Executable Test Vector for testRowWinHorizontally
    //  1. Fixture: new Main.CaroGame(10)
    //  2. Calls: play(0,0) -> true; play(1,0) -> true; play(0,1) -> true; play(1,1) -> true; play(0,2) -> true; play(1,2) -> true; play(0,3) -> true; play(1,3) -> true; play(0,4) -> true
    //  3. Expected: getWinner() == Character.valueOf('X'); isDraw() == false; getHistorySize() == 9; getCell(0,0)=='X', getCell(0,1)=='X', getCell(0,2)=='X', getCell(0,3)=='X', getCell(0,4)=='X'
    //  4. Derivation: 'X' starts and alternates with 'O'; the sequence creates five horizontal 'X' stones at row 0, columns 0-4; five-in-a-row triggers a win for 'X' on the final move; history counts each successful move (9); not a draw; currentPlayer remains the mover after terminal move.
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        // Play sequence for winning horizontally in row 0 with X
        Assertions.assertTrue(game.play(0, 0), "play(0,0) should succeed");
        Assertions.assertTrue(game.play(1, 0), "play(1,0) should succeed");
        Assertions.assertTrue(game.play(0, 1), "play(0,1) should succeed");
        Assertions.assertTrue(game.play(1, 1), "play(1,1) should succeed");
        Assertions.assertTrue(game.play(0, 2), "play(0,2) should succeed");
        Assertions.assertTrue(game.play(1, 2), "play(1,2) should succeed");
        Assertions.assertTrue(game.play(0, 3), "play(0,3) should succeed");
        Assertions.assertTrue(game.play(1, 3), "play(1,3) should succeed");
        Assertions.assertTrue(game.play(0, 4), "play(0,4) should succeed");

        // Verify winner and state after the winning play
        Assertions.assertEquals(Character.valueOf('X'), game.getWinner(), "Winner should be 'X'");
        Assertions.assertFalse(game.isDraw(), "Game should not be a draw");
        Assertions.assertEquals(9, game.getHistorySize(), "History size should be 9");
        Assertions.assertEquals(Main.CaroGame.PLAYER_O, game.getCurrentPlayer(), "'O' should remain current player after win");

        // Verify cells in winning row
        Assertions.assertEquals(Main.CaroGame.PLAYER_X, game.getCell(0, 0), "getCell(0,0) should be 'X'");
        Assertions.assertEquals(Main.CaroGame.PLAYER_X, game.getCell(0, 1), "getCell(0,1) should be 'X'");
        Assertions.assertEquals(Main.CaroGame.PLAYER_X, game.getCell(0, 2), "getCell(0,2) should be 'X'");
        Assertions.assertEquals(Main.CaroGame.PLAYER_X, game.getCell(0, 3), "getCell(0,3) should be 'X'");
        Assertions.assertEquals(Main.CaroGame.PLAYER_X, game.getCell(0, 4), "getCell(0,4) should be 'X'");
    }

    // Executable Test Vector for testInvalidMoveInvariance
    //  1. Fixture: new Main.CaroGame(3)
    //  2. Calls: play(0,0) -> true; play(0,0) -> false
    //  3. Expected: getCurrentPlayer() == 'O'; getHistorySize() == 1; getCell(0,0) == 'X'; getWinner() == null
    //  4. Derivation: First move legal, toggles to 'O'; second move invalid (occupied), returns false with no state changes; history unchanged, board cell remains 'X', no winner.
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);

        // Play first move and verify state
        Assertions.assertTrue(game.play(0, 0), "play(0,0) should succeed");
        Assertions.assertEquals(Main.CaroGame.PLAYER_O, game.getCurrentPlayer(), "'O' should now be current player after first move");

        // Attempt illegal second play to the same cell
        Assertions.assertFalse(game.play(0, 0), "play(0,0) should fail on second attempt to the same cell");

        // Verify that state remains unchanged
        Assertions.assertEquals(Main.CaroGame.PLAYER_O, game.getCurrentPlayer(), "'O' should still be current player after second invalid move");
        Assertions.assertEquals(1, game.getHistorySize(), "History size should remain 1 after second invalid move");
        Assertions.assertEquals(Main.CaroGame.PLAYER_X, game.getCell(0, 0), "getCell(0,0) should still be 'X'");
        Assertions.assertNull(game.getWinner(), "Winner should still be null after second invalid move");

    }
}