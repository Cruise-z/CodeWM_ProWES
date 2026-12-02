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
        assertNotNull(caroGame.getWinner());
        assertEquals(Character.valueOf(Main.CaroGame.PLAYER_X), caroGame.getWinner());
        assertFalse(caroGame.isDraw());
        assertEquals(9, caroGame.getHistorySize());
        
        // Check cell contents
        assertEquals(Main.CaroGame.PLAYER_X, caroGame.getCell(0, 0));
        assertEquals(Main.CaroGame.PLAYER_X, caroGame.getCell(0, 1));
        assertEquals(Main.CaroGame.PLAYER_X, caroGame.getCell(0, 2));
        assertEquals(Main.CaroGame.PLAYER_X, caroGame.getCell(0, 3));
        assertEquals(Main.CaroGame.PLAYER_X, caroGame.getCell(0, 4));

    }

    @Test
    public void testInvalidMoveInvariance() {
        // Arrange: Create an instance of CaroGame on a 3x3 board
        Main.CaroGame caroGame = new Main.CaroGame(3);

        // Act: Perform an initial valid move, then another move to the same cell
        boolean moveResult;
        moveResult = caroGame.play(0, 0);assertTrue(moveResult); 
        moveResult = caroGame.play(0, 0);assertFalse(moveResult); 
        
        // Assert: Verify the results
        // After the two moves, 'X' plays first, then tries to play again in the same cell
        // Therefore, 'X' attempts a move twice and the player should remain 'O'
        // Also check historySize remains 1 and the cell at (0,0) is 'X'
        // And there's no win or draw yet
        
        assertNotNull(caroGame.getCurrentPlayer());
        assertEquals(Main.CaroGame.PLAYER_O, caroGame.getCurrentPlayer());
        
        assertNotNull(caroGame.getCell(0, 0));
        assertEquals(Main.CaroGame.PLAYER_X, caroGame.getCell(0, 0));
        
        assertNotNull(caroGame.getHistorySize());
        assertEquals(1, caroGame.getHistorySize());

        // Check win/draw state
        assertNull(caroGame.getWinner());
        assertFalse(caroGame.isDraw());
    }

}