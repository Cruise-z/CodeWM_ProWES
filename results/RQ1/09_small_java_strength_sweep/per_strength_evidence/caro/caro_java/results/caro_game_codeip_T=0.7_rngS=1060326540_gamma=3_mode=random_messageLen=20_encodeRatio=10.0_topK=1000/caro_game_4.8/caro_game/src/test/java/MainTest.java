// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class MainTest {

    // A01 | Main | public static void main(String[] args) | Starts and returns without IO or GUI; may run a no-op demonstration; leaves no persistent global state.
    @Test
    public void testMainEntrypoint() {
        // Call Main.main with no arguments
        Main.main(new String[0]);
        // Since the method is a no-op by design and does nothing, there is nothing specific to verify.
        // This test merely confirms the method runs without exceptions.
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col).
    // A08 | Main.CaroGame | public char getCell(int row, int col) | Returns the cell content at (row,col): 'X', 'O', or ' ' (space).
    // A09 | Main.CaroGame | public int getHistorySize() | Returns the count of successful moves applied since the last reset.
    // A07 | Main.CaroGame | public boolean isDraw() | Returns true if the board is full and there is no winner; otherwise false.
    // A06 | Main.CaroGame | public Character getWinner() | Returns Character.valueOf('X') or Character.valueOf('O') if a winner exists, otherwise null.

    // testRowWinHorizontally
    // Fixture: new Main.CaroGame(10)
    //  2. Calls: play(0,0) -> true; play(1,0) -> true; play(0,1) -> true; play(1,1) -> true; play(0,2) -> true; play(1,2) -> true; play(0,3) -> true; play(1,3) -> true; play(0,4) -> true
    //  3. Expected: getWinner() == Character.valueOf('X'); isDraw() == false; getHistorySize() == 9; and getCell(0,0..4) == 'X'
    //  4. Derivation: ...
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        // Interleaving moves between players
        Assertions.assertTrue(game.play(0, 0));
        Assertions.assertTrue(game.play(1, 0));
        Assertions.assertTrue(game.play(0, 1));
        Assertions.assertTrue(game.play(1, 1));
        Assertions.assertTrue(game.play(0, 2));
        Assertions.assertTrue(game.play(1, 2));
        Assertions.assertTrue(game.play(0, 3));
        Assertions.assertTrue(game.play(1, 3));
        Assertions.assertTrue(game.play(0, 4)); // This move wins for X in horizontal line

        // Verify winner is X
        Assertions.assertEquals(Character.valueOf('X'), game.getWinner());
        // Verify it's not a draw
        Assertions.assertFalse(game.isDraw());
        // Verify correct history size (9)
        Assertions.assertEquals(9, game.getHistorySize());

        // Verify correct board cell states for the winning row
        Assertions.assertEquals('X', game.getCell(0, 0));
        Assertions.assertEquals('X', game.getCell(0, 1));
        Assertions.assertEquals('X', game.getCell(0, 2));
        Assertions.assertEquals('X', game.getCell(0, 3));
        Assertions.assertEquals('X', game.getCell(0, 4));
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col).
    // A09 | Main.CaroGame | public int getHistorySize() | Returns the count of successful moves applied since the last reset.
    // A08 | Main.CaroGame | public char getCell(int row, int col) | Returns the cell content at (row,col): 'X', 'O', or ' ' (space).
    // A07 | Main.CaroGame | public boolean isDraw() | Returns true if the board is full and there is no winner; otherwise false.
    // A06 | Main.CaroGame | public Character getWinner() | Returns Character.valueOf('X') or Character.valueOf('O') if a winner exists, otherwise null.

    // testInvalidMoveInvariance
    // Fixture: new Main.CaroGame(3)
    //  2. Calls: play(0,0) -> true; play(0,0) -> false
    //  3. Expected: getCurrentPlayer() == 'O'; getHistorySize() == 1; getCell(0,0) == 'X'; getWinner() == null
    //  4. Derivation: ...
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);

        // Player 'X' makes a legal first move
        Assertions.assertTrue(game.play(0, 0));
        // Verify first move results in state update and correct player alternating to O
        Assertions.assertEquals(Main.CaroGame.PLAYER_O, game.getCurrentPlayer());
        // Verify correct history size (1)
        Assertions.assertEquals(1, game.getHistorySize());

        // Player 'O' tries to make an invalid move to the same cell
        Assertions.assertFalse(game.play(0, 0));
        // Verify state remains the same with no change and still current player being O (no alternation)
        Assertions.assertEquals(Main.CaroGame.PLAYER_O, game.getCurrentPlayer());
        // Verify correct history size remains (still 1, as second play was rejected)
        Assertions.assertEquals(1, game.getHistorySize());

        // Verify correct board cell states
        Assertions.assertEquals(Main.CaroGame.PLAYER_X, game.getCell(0, 0));
    }
}