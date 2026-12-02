
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testRowWinHorizontally() {
        // Fixture:
        Main.CaroGame game = new Main.CaroGame(10);

        // Calls:
        assertTrue(game.play(0, 0));     // 1. X
        assertTrue(game.play(1, 0));     // 1. O
        assertTrue(game.play(0, 1));     // 2. X
        assertTrue(game.play(1, 1));     // 2. O
        assertTrue(game.play(0, 2));     // 3. X
        assertTrue(game.play(1, 2));     // 3. O
        assertTrue(game.play(0, 3));     // 4. X
        assertTrue(game.play(1, 3));     // 4. O
        assertTrue(game.play(0, 4));     // 5. X wins!

        // Expected:
        assertEquals(Character.valueOf('X'), game.getWinner());
        assertFalse(game.isDraw());
        assertEquals(9, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertEquals('X', game.getCell(0, 1));
        assertEquals('X', game.getCell(0, 2));
        assertEquals('X', game.getCell(0, 3));
        assertEquals('X', game.getCell(0, 4));
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Fixture:
        Main.CaroGame game = new Main.CaroGame(3);

        // Calls:
        assertTrue(game.play(0, 0));     // 1. X
        assertFalse(game.play(0, 0));    // 1. X attempts re play, which is invalid

        // Expected:
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }

    @Test
    public void testMainEntrypoint() {
        // Fixture:
        // Note: there is no additional setup or instance needs as the main does nothing according to PRD.

        // Calls:
        Main.main(new String[0]);

        // Expected:
        // By nature of passing with no throws, this meets condition where no additional verification is required via getter or assertion,
        // apart from passing with no throwables which signals success for non-I/O behavior in entry point main as per docs of PRD/system-spec/task-document/Test.
    }
}