import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Call main entry point
        Main.main(new String[0]);
    }

    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        // Interleaved moves forming 5 in a row horizontally for player 'X'
        assertTrue(game.play(0, 0));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(1, 0));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(0, 1));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(1, 1));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(0, 2));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(1, 2));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(0, 3));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(1, 3));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(0, 4));

        // Validate the state after the winning move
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
        Main.CaroGame game = new Main.CaroGame(3);

        // First move is valid
        assertTrue(game.play(0, 0));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        // Second move is to the same cell and should be invalid
        assertFalse(game.play(0, 0));

        // Validate the state remained unchanged
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
        assertFalse(game.isDraw());
    }
}