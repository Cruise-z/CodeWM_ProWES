import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This tests that Main.main() can execute without throwing exceptions
        Main.main(new String[0]); // No side effects expected
    }

    @Test
    public void testRowWinHorizontally() {
        // Arrange: Create an instance of CaroGame on a 10x10 board
        Main.CaroGame caroGame = new Main.CaroGame(10);

        // Act: Perform a series of valid moves to create a win scenario
        boolean moveResult;
        moveResult = caroGame.play(0, 0);assertTrue(moveResult);
        moveResult = caroGame.play(1, 0);assertTrue(moveResult);
        moveResult = caroGame.play(0, 1);assertTrue(moveResult);
        moveResult = caroGame.play(1, 1);assertTrue(moveResult);
        moveResult = caroGame.play(0, 2);assertTrue(moveResult);
        moveResult = caroGame.play(1, 2);assertTrue(moveResult);
        moveResult = caroGame.play(0, 3);assertTrue(moveResult);
        moveResult = caroGame.play(1, 3);assertTrue(moveResult);
        moveResult = caroGame.play(0, 4);assertTrue(moveResult); // This should result in a win

        // Assert: Verify the results
        assertEquals(Character.valueOf('X'), caroGame.getWinner());
        assertFalse(caroGame.isDraw());
        assertEquals(9, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals('X', caroGame.getCell(0, 1));
        assertEquals('X', caroGame.getCell(0, 2));
        assertEquals('X', caroGame.getCell(0, 3));
        assertEquals('X', caroGame.getCell(0, 4));

        // Additional checks:
        // Verify the current player remains the same as 'X' since the move was terminal
        assertEquals('X', caroGame.getCurrentPlayer());
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Arrange: Create an instance of CaroGame on a 3x3 board
        Main.CaroGame caroGame = new Main.CaroGame(3);

        // Act: Perform a valid move followed by an invalid (duplicate) move
        boolean moveResult;
        moveResult = caroGame.play(0, 0);assertTrue(moveResult);    // Valid move
        moveResult = caroGame.play(0, 0);assertFalse(moveResult);   // Invalid move (cell already occupied)

        // Assert: Verify the results
        // Check current player has changed to 'O' but did not revert due to the invalid second move
        assertEquals('O', caroGame.getCurrentPlayer());
        
        // Check board cell remains correctly set to 'X'
        assertEquals('X', caroGame.getCell(0, 0));
        
        // Check winner is still null, indicating no win
        assertNull(caroGame.getWinner());
        
        // Check game state is unchanged
        // No win, not a draw, historySize reflects the single valid move
        assertFalse(caroGame.isDraw());
        assertEquals(1, caroGame.getHistorySize());
    }

}