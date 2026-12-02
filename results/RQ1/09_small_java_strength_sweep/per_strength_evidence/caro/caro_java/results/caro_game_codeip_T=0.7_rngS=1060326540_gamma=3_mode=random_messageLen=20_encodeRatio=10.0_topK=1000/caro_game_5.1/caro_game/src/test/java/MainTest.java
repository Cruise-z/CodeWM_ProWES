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
        Assertions.assertEquals(9, game.getHistorySize(), "'History' should count each of the 9 plays.");

        // Verify that cells are correctly placed and contain 'X' as expected.
        for (int i = 0; i <= 4; i++) {
            Assertions.assertEquals('X', game.getCell(0, i), "Expected X in cell [0, " + i + "], found " + game.getCell(0, i) + " instead.");
        }
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col).
    // A03 | Main.CaroGame | public int getSize()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A09 | Main.CaroGame | public int getHistorySize()
    // A07 | Main.CaroGame | public boolean isDraw()
    // A06 | Main.CaroGame | public Character getWinner()
    // A04 | Main.CaroGame | public char getCurrentPlayer() | Returns 'X' or 'O' indicating the next player to act while the game is not terminal. After a terminal move, remains the mover (no toggle).
    // Executable Test Vectors for testInvalidMoveInvariance:
    //  1. Fixture: new Main.CaroGame(3)
    //  2. Calls: play(0,0) -> true; play(0,0) -> false
    //  3. Expected: getCurrentPlayer() == 'O'; getHistorySize() == 1; getCell(0,0) == 'X'; getWinner() == null
    //  4. Derivation: ...
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);

        // Play sequence for testing invalid move invariance: first legal play, then invalid play to the same cell.
        Assertions.assertTrue(game.play(0, 0), "play(0, 0) failed");
        Assertions.assertFalse(game.play(0, 0), "Second play(0, 0) succeeded illegally");

        // Verify that after the second play, O becomes the next mover and the state remains invariant apart from the initial play.
        Assertions.assertEquals('O', game.getCurrentPlayer(), "'O' should now be the next mover after an invalid move.");
        Assertions.assertEquals(1, game.getHistorySize(), "'History' should only account for the 1 legal play.");
        Assertions.assertEquals('X', game.getCell(0, 0), "Expected X in cell [0, 0], found " + game.getCell(0, 0) + " instead.");
        Assertions.assertNull(game.getWinner(), "'Winner' should remain null after an invalid move.");
        Assertions.assertFalse(game.isDraw(), "'Draw' should remain false since the game is neither finished nor is the board full.");
    }
}