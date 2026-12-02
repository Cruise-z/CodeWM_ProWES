import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Exercise: Call the main method
        Main.main(new String[0]);

        // Verify: No exceptions are thrown, no persistent global state is left
        // This is a no-op, so no additional verification is necessary beyond ensuring it doesn't crash
    }

    @Test
    public void testRowWinHorizontally() {
        // Arrange: Create a new CaroGame on a 10x10 board and make moves
        Main.CaroGame game = new Main.CaroGame(10);

        // Interleaving moves between players X and O
        game.play(0, 0);
        game.play(1, 0);
        game.play(0, 1);
        game.play(1, 1);
        game.play(0, 2);
        game.play(1, 2);
        game.play(0, 3);
        game.play(1, 3);
        boolean lastMoveResult = game.play(0, 4);

        // Verify the final state of the game
        assertTrue(lastMoveResult, "Last play(0,4) should be successful.");
        assertEquals(Character.valueOf('X'), game.getWinner(), "Player X should be the winner.");
        assertFalse(game.isDraw(), "There should be no draw condition.");
        assertEquals(9, game.getHistorySize(), "History size should be equal to total moves played.");

        // Verify specific cell contents
        char[] expectedCells = {'X', 'X', 'X', 'X', 'X'};
        for (int i = 0; i < expectedCells.length; i++) {
            assertEquals(expectedCells[i], game.getCell(0, i), "Cell (0,"+i+") should contain " + expectedCells[i]);
        }

        // Verify the current player remains the mover after the terminal move
        assertEquals('X', game.getCurrentPlayer());
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Arrange: Create a new CaroGame on a 3x3 board and make the first valid move
        Main.CaroGame game = new Main.CaroGame(3);

        // Make the first valid move
        boolean firstMoveResult = game.play(0, 0);

        // Attempt to play again in the same cell
        boolean secondMoveResult = game.play(0, 0);

        // Verify the results
        assertTrue(firstMoveResult, "First play(0,0) should be successful.");
        assertFalse(secondMoveResult, "Subsequent play(0,0) should fail as cell (0,0) is already occupied.");

        // Verify the current player remains the same
        assertEquals('O', game.getCurrentPlayer());

        // Verify the move was recorded correctly
        assertEquals(1, game.getHistorySize());
        
        // Verify the cell contents
        assertEquals('X', game.getCell(0, 0));
        // Verify no winner is declared
        assertNull(game.getWinner());
    }

    @Test
    public void testBoardReset() {
        // Arrange: Create a new CaroGame on a 3x3 board and make some valid moves
        Main.CaroGame game = new Main.CaroGame(3);

        // Make the first valid move
        game.play(0, 0);
        game.play(1, 0);
        game.play(2, 0);

        // Verify the current state of the game
        assertNotNull(game.getWinner());
        assertEquals(3, game.getHistorySize());

        // Reset the game
        game.reset();

        // Verify the post-reset state
        assertNotNull(game.getBoard(), "Board should be non-null.");
        
        // Verify the current state of all cells
        char emptyCell = ' ';
        for (int row = 0; row < game.getSize(); row++) {
            for (int col = 0; col < game.getSize(); col++) {
                assertEquals(emptyCell, game.getCell(row, col), "Cell ("+ row +","+ col +") should be empty.");
            }
        }

        // Verify the current state of other variables
        char currentPlayer = 'X'; 
        boolean draw = false;
        int historySize = 0;
        assertNull(game.getWinner());
        assertEquals(draw, game.isDraw());
        assertEquals(game.getSize(), 3); 
        assertEquals(game.getCurrentPlayer(), currentPlayer);
        assertEquals(game.getHistorySize(), historySize); 
        // Verify the current state of other variables remain in initial state
    }

    @Test
    public void testBoardInitialization() {
        // Arrange: Create a new CaroGame on a 3x3 board and make some valid moves
        Main.CaroGame game = new Main.CaroGame(3);

        // Verify the current state of all cells
        char emptyCell = ' '; 
        int historySize = 0;
        char currentPlayer = 'X';

        // Verify the current state of all cells
        for (int row = 0; row < game.getSize(); row++) {
            for (int col = 0; col < game.getSize(); col++) {
                assertEquals(emptyCell, game.getCell(row, col), "Cell (row="+ row +",col="+ col +") should be empty.");
            }
        }

        // Verify the current state of other variables remain in initial state
        assertNotNull(game.getBoard(), "Board should be non-null.");
        assertEquals(draw, game.isDraw());
        assertNotNull(currentPlayer, game.getCurrentPlayer());
        assertNotNull(historySize, game.getHistorySize());
    }

    @Test
    public void testBoardBounds() {
        // Arrange: Create a new CaroGame on a 3x3 board and make some valid moves
        Main.CaroGame game = new Main.CaroGame(3);

        // Verify the current state of all cells
        // Attempt to play outside the bounds of the 3x3 board and verify that IndexOutOfBoundsException is thrown
        Exception e = assertThrows(IndexOutOfBoundsException.class, () -> { 
                game.getCell(-1, -1);
            });

        // Verify the message
        String expectedMessage = "";
        String message = e.getMessage();
        // Note that IndexOutOfBoundsException doesn't guarantee any specific output message, thus checking for null message
        assertNull(message, "IndexOutOfBoundsException should be thrown with null message for out-of-bounds coordinate.");
    }

}