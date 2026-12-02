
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
        // Fixture: New game instance with board size 10x10
        Main.CaroGame caroGame = new Main.CaroGame(10);

        // Calls: Play sequence creating a horizontal win for player X in row 0
        boolean result1 = caroGame.play(0, 0);
        boolean result2 = caroGame.play(1, 0);
        boolean result3 = caroGame.play(0, 1);
        boolean result4 = caroGame.play(1, 1);
        boolean result5 = caroGame.play(0, 2);
        boolean result6 = caroGame.play(1, 2);
        boolean result7 = caroGame.play(0, 3);
        boolean result8 = caroGame.play(1, 3);
        boolean result9 = caroGame.play(0, 4);

        // Expected results: Successful play results, winner is X, game is not a draw, history is 9, cells are set correctly
        assertAll(
            () -> assertTrue(result1),
            () -> assertTrue(result2),
            () -> assertTrue(result3),
            () -> assertTrue(result4),
            () -> assertTrue(result5),
            () -> assertTrue(result6),
            () -> assertTrue(result7),
            () -> assertTrue(result8),
            () -> assertTrue(result9),
            () -> assertEquals(Character.valueOf('X'), caroGame.getWinner()),
            () -> assertFalse(caroGame.isDraw()),
            () -> assertEquals(9, caroGame.getHistorySize()),
            () -> assertEquals('X', caroGame.getCell(0, 0)),
            () -> assertEquals('X', caroGame.getCell(0, 1)),
            () -> assertEquals('X', caroGame.getCell(0, 2)),
            () -> assertEquals('X', caroGame.getCell(0, 3)),
            () -> assertEquals('X', caroGame.getCell(0, 4))
        );
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Fixture: New game instance with board size 3x3
        Main.CaroGame caroGame = new Main.CaroGame(3);

        // Calls: Play the same position twice, expecting the first play to succeed and second to fail
        boolean result1 = caroGame.play(0, 0);
        boolean result2 = caroGame.play(0, 0);

        // Expected results: Successful play result first time and failure second, player alternation occurs, cell remains unchanged, winner is still null
        assertAll(
            () -> assertTrue(result1),
            () -> assertFalse(result2),
            () -> assertEquals('O', caroGame.getCurrentPlayer()),
            () -> assertEquals(1, caroGame.getHistorySize()),
            () -> assertEquals('X', caroGame.getCell(0, 0)),
            () -> assertNull(caroGame.getWinner())
        );
    }
}