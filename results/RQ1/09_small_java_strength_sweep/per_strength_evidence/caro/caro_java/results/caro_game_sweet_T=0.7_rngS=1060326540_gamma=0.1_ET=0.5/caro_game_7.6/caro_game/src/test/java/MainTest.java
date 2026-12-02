
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testRowWinHorizontally() {
        // Fixture:
        Main.CaroGame game = new Main.CaroGame(10);

        // Calls:
        assertTrue(game.play(0, 0));     // 9 moves, first X
        assertTrue(game.play(1, 0));     // 9 moves, first O
        assertTrue(game.play(0, 1));     // 9 moves, second X
        assertTrue(game.play(1, 1));     // 9 moves, second O
        assertTrue(game.play(0, 2));     // 9 moves, third X
        assertTrue(game.play(1, 2));     // 9 moves, third O
        assertTrue(game.play(0, 3));     // 9 moves, fourth X
        assertTrue(game.play(1, 3));     // 9 moves, fourth O
        assertTrue(game.play(0, 4));     // 9 moves, fifth X wins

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
        assertTrue(game.play(0, 0));     // first X
        assertFalse(game.play(0, 0));    // first X attempts re-play

        // Expected:
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }

    @Test
    public void testMainEntrypoint() {
        // Fixture:
        // Note: there is no additional setup or objects for this test,
        //       because we want to ensure that our main does return immediately
        //       no throwables and maintains clean entry point semantics

        // Calls:
        Main.main(new String[0]);

        // Expected:
        // By nature of performing headless, this should implicitly verify correctness;
        //  however if you desire specific, this might involve more nuanced
        //  instrumentation beyond just basic method calls, which we do not intend from task spec here, hence
        //  relying entirely as the absence of thrown execpetions in entry point main
    }
}