import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Call the entry point
        Main.main(new String[0]);
        // No assertion needed as it should return without exception and no persistent state
    }

    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        // Interleaved moves resulting in a horizontal win for 'X'
        assertTrue(game.play(0, 0));
        assertTrue(game.play(1, 0));
        assertTrue(game.play(0, 1));
        assertTrue(game.play(1, 1));
        assertTrue(game.play(0, 2));
        assertTrue(game.play(1, 2));
        assertTrue(game.play(0, 3));
        assertTrue(game.play(1, 3));
        assertTrue(game.play(0, 4));

        // Verify win condition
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

        // Second move is to the same cell, which is now occupied
        assertFalse(game.play(0, 0));

        // Verify that the state has not changed
        assertEquals('O', game.getCurrentPlayer()); // Current player toggles
        assertEquals(1, game.getHistorySize()); // History size remains the same
        assertEquals('X', game.getCell(0, 0)); // First move cell remains unchanged
        assertNull(game.getWinner()); // No winner yet
    }
}