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
        assertFalse(secondMoveResult, "Subsequent play(0,0) should fail as cell is already occupied.");

        // Verify the current state of the game
        char firstMovePlayer = 'X'; // As X starts the game
        char secondMovePlayer = 'X'; // As the move was failed to alternate

        // Verify the current player remains the same
        assertEquals(secondMovePlayer, game.getCurrentPlayer());

        // Verify the cell contents
        char firstMoveContent = firstMovePlayer;
        char secondMoveContent = firstMoveContent; // Cell content should remain unchanged
        assertEquals(firstMoveContent, game.getCell(0, 0));

        // Verify the move did not increment the historySize or alter the move counter (only first valid move counted)
        int historySizeAtEndOfTest = 1;
        int historySizeActual = game.getHistorySize();

        // Verify the move did not set a winner (since no valid win could occur from the above)
        char winnerContent = ' '; // No win
        char winnerContentResultActual = (game.getWinner()== null) ? ' ' : (char)( game.getWinner().intValue()); // Convert Character object to primitive for assertion

        // Verify the move did not set a draw state
        boolean drawContent = false;
        boolean drawContentResultActual = game.isDraw();
        boolean drawContentResultExpected = drawContent;

        // Verify the results
        assertEquals(secondMovePlayer, game.getCurrentPlayer());
        assertEquals(firstMoveContent, secondMoveContent);
        assertEquals(firstMoveContent, game.getCell(0, 0));
        assertEquals(winnerContent, winnerContentResultActual);
        assertEquals(drawContentResultExpected, drawContentResultActual);
        assertEquals(historySizeAtEndOfTest, historySizeActual);
    }
}