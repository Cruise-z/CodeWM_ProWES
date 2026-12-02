import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that the main method returns normally without exceptions
        Main.main(new String[0]);
        // Since main is specified to perform no IO, no exit, and no persistent mutations, we just expect it to return.
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: new game with a 10x10 board
        Main.CaroGame game = new Main.CaroGame(10);

        // Sequence of plays: X, O, X, O, ..., X
        assertTrue(game.play(0, 0)); // X
        assertTrue(game.play(1, 0)); // O
        assertTrue(game.play(0, 1)); // X
        assertTrue(game.play(1, 1)); // O
        assertTrue(game.play(0, 2)); // X
        assertTrue(game.play(1, 2)); // O
        assertTrue(game.play(0, 3)); // X
        assertTrue(game.play(1, 3)); // O
        assertTrue(game.play(0, 4)); // X

        // Expected results after final move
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
        // Fixture: new game with a 3x3 board
        Main.CaroGame game = new Main.CaroGame(3);

        // First play is valid
        assertTrue(game.play(0, 0)); // X

        // Second play is invalid (cell (0,0) is already occupied)
        assertFalse(game.play(0, 0)); // O

        // Expected results after second play
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }
}