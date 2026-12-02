
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Test case for checking a horizontal win with interleaved moves on a 10x10 board
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        // Interleaved moves leading to a horizontal win for 'X'
        assertTrue(game.play(0, 0));
        assertTrue(game.play(1, 0));
        assertTrue(game.play(0, 1));
        assertTrue(game.play(1, 1));
        assertTrue(game.play(0, 2));
        assertTrue(game.play(1, 2));
        assertTrue(game.play(0, 3));
        assertTrue(game.play(1, 3));
        assertTrue(game.play(0, 4)); // 'X' wins here

        assertEquals(Character.valueOf('X'), game.getWinner());
        assertFalse(game.isDraw());
        assertEquals(9, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertEquals('X', game.getCell(0, 1));
        assertEquals('X', game.getCell(0, 2));
        assertEquals('X', game.getCell(0, 3));
        assertEquals('X', game.getCell(0, 4));
    }

    // Test case for checking invalid move invariance on a 3x3 board
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);

        // First valid move
        assertTrue(game.play(0, 0));
        assertEquals('X', game.getCell(0, 0));
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());

        // Second invalid move to the same cell
        assertFalse(game.play(0, 0));
        assertEquals('X', game.getCell(0, 0));
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertNull(game.getWinner());
    }

    // Test case for the main entrypoint
    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // Since main is a no-op demonstration, we only assert that it completes without exceptions
    }
}