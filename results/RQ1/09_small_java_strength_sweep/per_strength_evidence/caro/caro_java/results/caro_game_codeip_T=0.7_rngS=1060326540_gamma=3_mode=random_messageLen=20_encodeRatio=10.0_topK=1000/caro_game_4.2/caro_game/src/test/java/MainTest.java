// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    // A01 | Main | public static void main(String[] args) | Starts and returns without IO or GUI; may run a no-op demonstration; leaves no persistent global state.
    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // Expected: No exception, no side effect, nothing else asserted as per protocol.
    }

    // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col).
    // A03 | Main.CaroGame | public int getSize()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A09 | Main.CaroGame | public int getHistorySize()
    // A07 | Main.CaroGame | public boolean isDraw()
    // A06 | Main.CaroGame | public Character getWinner()
    // A10 | Main.CaroGame | public void reset() | Resets the game to initial state: empty board, current player 'X', winner null, draw=false, history size 0.

    // Executable Test Vector
    // Fixture: new Main.CaroGame(10)
    // Calls: play(0,0) -> true; play(1,0) -> true; play(0,1) -> true; play(1,1) -> true; play(0,2) -> true; play(1,2) -> true; play(0,3) -> true; play(1,3) -> true; play(0,4) -> true
    // Expected: getWinner() == Character.valueOf('X'); isDraw() == false; getHistorySize() == 9; and getCell(0,0..4) == 'X'
    // Derivation: 'X' starts and alternates with 'O'; the sequence creates five horizontal 'X' stones at row 0, columns 0-4; five-in-a-row triggers a win for 'X' on the final move; history counts each successful move (9); not a draw; currentPlayer remains the mover after terminal move.
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        Assertions.assertTrue(game.play(0, 0));
        Assertions.assertTrue(game.play(1, 0));
        Assertions.assertTrue(game.play(0, 1));
        Assertions.assertTrue(game.play(1, 1));
        Assertions.assertTrue(game.play(0, 2));
        Assertions.assertTrue(game.play(1, 2));
        Assertions.assertTrue(game.play(0, 3));
        Assertions.assertTrue(game.play(1, 3));
        Assertions.assertTrue(game.play(0, 4)); // Fifth in a row for X.

        Assertions.assertEquals(Character.valueOf('X'), game.getWinner());
        Assertions.assertFalse(game.isDraw());
        Assertions.assertEquals(9, game.getHistorySize());

        for (int i = 0; i <= 4; i++) {
            Assertions.assertEquals('X', game.getCell(0, i));
        }
        // Additional state checks
        Assertions.assertEquals(10, game.getSize()); 
        Assertions.assertEquals('X', game.getCurrentPlayer()); 
    }

    // Executable Test Vector
    // Fixture: new Main.CaroGame(3)
    // Calls: play(0,0) -> true; play(0,0) -> false
    // Expected: getCurrentPlayer() == 'O'; getHistorySize() == 1; getCell(0,0) == 'X'; getWinner() == null
    // Derivation: First move legal, toggles to 'O'; second move invalid (occupied), returns false with no state changes; history unchanged, board cell remains 'X', no winner.
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);

        Assertions.assertTrue(game.play(0, 0));
        Assertions.assertFalse(game.play(0, 0));
            
        Assertions.assertEquals(Main.CaroGame.PLAYER_O, game.getCurrentPlayer());
        Assertions.assertEquals(1, game.getHistorySize());
        Assertions.assertEquals(Main.CaroGame.PLAYER_X, game.getCell(0, 0));
        Assertions.assertNull(game.getWinner());
        // Additional state checks
        Assertions.assertEquals(3, game.getSize());
    }
}