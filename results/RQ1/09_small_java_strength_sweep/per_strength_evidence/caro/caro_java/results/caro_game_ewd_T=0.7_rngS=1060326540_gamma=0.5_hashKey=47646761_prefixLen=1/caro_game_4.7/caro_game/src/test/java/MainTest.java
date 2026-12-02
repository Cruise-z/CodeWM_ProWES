
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None, Main has no side-effects or input/output operations.
        // Calls: Main.main(String[] args)
        Main.main(new String[0]);
        // Expected: Main.main completes without exceptions
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: New game instance with board size 10x10.
        Main.CaroGame caroGame = new Main.CaroGame(10);

        // Calls: Play a series of legal moves to achieve horizontal win.
        boolean result1 = caroGame.play(0, 0);
        boolean result2 = caroGame.play(0, 5);
        boolean result3 = caroGame.play(0, 1);
        boolean result4 = caroGame.play(0, 6);
        boolean result5 = caroGame.play(0, 2);
        boolean result6 = caroGame.play(0, 7);
        boolean result7 = caroGame.play(0, 3);
        boolean result8 = caroGame.play(0, 8);
        boolean result9 = caroGame.play(0, 4);

        // Assert that all play calls were successful
        assertTrue(result1 && result2 && result3 && result4 && result5 && result6 &&
                   result7 && result8 && result9, "Moves failed unexpectedly.");

        // Assert that player X wins the game.
        assertEquals(Character.valueOf('X'), caroGame.getWinner());

        // Assert that it's not a draw
        assertFalse(caroGame.isDraw(), "The game ended in a draw unexpectedly.");

        // Assert that historySize is incremented correctly (nine legal moves).
        assertEquals(9, caroGame.getHistorySize());

        // Assert that cells contain correct player marks.
        for (int col = 0; col < 5; col++) {
            assertEquals('X', caroGame.getCell(0, col));
        }
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Fixture: New game instance with board size 3x3.
        Main.CaroGame caroGame = new Main.CaroGame(3);

        // Calls: Play a legal and subsequent illegal move at the same position.
        boolean result1 = caroGame.play(0, 0);
        boolean result2 = caroGame.play(0, 0);

        // Assert that only the legal move succeeds.
        assertTrue(result1, "Legal move at (0, 0) failed unexpectedly.");
        assertFalse(result2, "Invalid move at (0, 0) succeeded.");

        // Assert that currentPlayer toggled correctly after first legal play.
        assertEquals('O', caroGame.getCurrentPlayer());

        // Assert that historySize is incremented correctly (one successful legal play).
        assertEquals(1, caroGame.getHistorySize());

        // Assert that cell remains marked by the legal play.
        assertEquals('X', caroGame.getCell(0, 0));

        // Assert that no winner is yet determined.
        assertNull(caroGame.getWinner());

        // Assert that it's not a draw
        assertFalse(caroGame.isDraw(), "The game ended in a draw unexpectedly.");
    }
}