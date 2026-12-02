// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class MainTest {

    // A01 | Main | public static void main(String[] args) | Starts and returns without IO or GUI; may run a no-op demonstration; leaves no persistent global state.
    @Test
    public void testMainEntrypoint() {
        // Call Main.main with no arguments
        Main.main(new String[0]);
        // Since the method is meant to be a no-op, we're just checking that no exceptions are thrown.
        // This test method ensures that no side effects occur and the method completes normally.
        Assertions.assertTrue(true, "main should run successfully without throwing an exception.");
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col).
    // A03 | Main.CaroGame | public int getSize()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A09 | Main.CaroGame | public int getHistorySize()
    // A07 | Main.CaroGame | public boolean isDraw()
    // A06 | Main.CaroGame | public Character getWinner()
    // Executable Test Vectors for testRowWinHorizontally:
    //  1. Fixture: new Main.CaroGame(10)
    //  2. Calls: play(0,0) -> true; play(1,0) -> true; play(0,1) -> true; play(1,1) -> true; play(0,2) -> true; play(1,2) -> true; play(0,3) -> true; play(1,3) -> true; play(0,4) -> true
    //  3. Expected: getWinner() == Character.valueOf('X'); isDraw() == false; getHistorySize() == 9; and getCell(0,0..4) == 'X'
    //  4. Derivation: ...
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        // Play sequence for testing a horizontal win by 'X' at row 0, columns 0-4.
        Assertions.assertTrue(game.play(0, 0), "play(0, 0) failed");
        Assertions.assertTrue(game.play(1, 0), "play(1, 0) failed");
        Assertions.assertTrue(game.play(0, 1), "play(0, 1) failed");
        Assertions.assertTrue(game.play(1, 1), "play(1, 1) failed");
        Assertions.assertTrue(game.play(0, 2), "play(0, 2) failed");
        Assertions.assertTrue(game.play(1, 2), "play(1, 2) failed");
        Assertions.assertTrue(game.play(0, 3), "play(0, 3) failed");
        Assertions.assertTrue(game.play(1, 3), "play(1, 3) failed");
        Assertions.assertTrue(game.play(0, 4), "play(0, 4) failed");

        // Verify that after the final legal play, X is the winner.
        Assertions.assertEquals(Character.valueOf('X'), game.getWinner(), "'X' should win after the sequence.");
        Assertions.assertFalse(game.isDraw(), "Game should not be declared as a draw.");
        Assertions.assertEquals(9, game.getHistorySize(), "'History' should count each of nine legal moves.");
        Assertions.assertEquals(Main.CaroGame.PLAYER_X, game.getCell(0, 0), "Expected player X in cell [0,0].");
        Assertions.assertEquals(Main.CaroGame.PLAYER_X, game.getCell(0, 1), "Expected player X in cell [0,1].");
        Assertions.assertEquals(Main.CaroGame.PLAYER_X, game.getCell(0, 2), "Expected player X in cell [0,2].");
        Assertions.assertEquals(Main.CaroGame.PLAYER_X, game.getCell(0, 3), "Expected player X in cell [0,3].");
        Assertions.assertEquals(Main.CaroGame.PLAYER_X, game.getCell(0, 4), "Expected player X in cell [0,4].");

    }

    // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col).
    // A09 | Main.CaroGame | public int getHistorySize()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A07 | Main.CaroGame | public boolean isDraw()
    // A06 | Main.CaroGame | public Character getWinner()
    // A03 | Main.CaroGame | public int getSize()
    // A04 | Main.CaroGame | public char getCurrentPlayer()
    // Executable Test Vectors for testInvalidMoveInvariance:
    //  1. Fixture: new Main.CaroGame(3)
    //  2. Calls: play(0,0) -> true; play(0,0) -> false
    //  3. Expected: getCurrentPlayer() == 'O'; historySize == 1; and cell [0,0]== 'X' and no winner.
    //  4. Derivation: ...
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);

        // Play sequence for testing invalid move invariance, specifically attempting a second play in an already filled spot.
        Assertions.assertTrue(game.play(0, 0), "play(0, 0) failed");
        Assertions.assertFalse(game.play(0, 0), "play(0, 0) succeeded again, which it shouldn't.");

        // Verify that after an invalid play, game's state remains unaffected and the next move is still valid for the opposite player.
        Assertions.assertEquals(Main.CaroGame.PLAYER_O, game.getCurrentPlayer(), "'O' should now be the next player to play.");
        Assertions.assertEquals(1, game.getHistorySize(), "'History' should only have counted one successful play.");
        Assertions.assertEquals(Main.CaroGame.PLAYER_X, game.getCell(0, 0), "Expected player X in cell [0,0].");

        // Ensure that no win, loss or game draw conditions have prematurely occurred due to the invalid play.
        Assertions.assertNull(game.getWinner(), "'No winning state detected prematurely.");
        Assertions.assertFalse(game.isDraw(), "'No early game draw declared.");
    }
}