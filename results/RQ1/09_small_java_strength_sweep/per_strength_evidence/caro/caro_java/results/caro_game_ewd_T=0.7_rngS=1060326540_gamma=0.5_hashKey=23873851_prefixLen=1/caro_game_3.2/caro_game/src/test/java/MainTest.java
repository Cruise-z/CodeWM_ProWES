import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that the main method runs without throwing any exceptions
        Main.main(new String[0]);
        // No persistent state is expected to be modified, thus no assertions needed
    }

    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        // Interleaved legal moves on a 10x10 board to create a horizontal win for 'X'
        assertTrue(game.play(0, 0));
        game.play(1, 0);
        assertTrue(game.play(0, 1));
        game.play(1, 1);
        assertTrue(game.play(0, 2));
        game.play(1, 2);
        assertTrue(game.play(0, 3));
        game.play(1, 3);
        assertTrue(game.play(0, 4));

        // Verify the expected state after the final move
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

        // First move by 'X' is valid
        assertTrue(game.play(0, 0));
        // Second move to the same cell by 'O' is invalid
        assertFalse(game.play(0, 0));

        // Verify the state after the two moves
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }

    @Test
    public void testResetFunctionality() {
        Main.CaroGame game = new Main.CaroGame(3);

        // Make some moves
        game.play(0, 0);
        game.play(1, 0);
        game.play(0, 1);
        game.play(1, 1);
        game.play(0, 2);

        // Verify the state before reset
        assertNotNull(game.getWinner());
        assertEquals(5, game.getHistorySize());

        // Reset the game
        game.reset();

        // Verify the state after reset
        assertNull(game.getWinner());
        assertFalse(game.isDraw());
        assertEquals(0, game.getHistorySize());
        assertEquals('X', game.getCurrentPlayer());
        assertEquals(' ', game.getCell(0, 0));
        assertEquals(' ', game.getCell(1, 0));
        assertEquals(' ', game.getCell(0, 1));
        assertEquals(' ', game.getCell(1, 1));
        assertEquals(' ', game.getCell(0, 2));
    }

    @Test
    public void testDrawGame() {
        Main.CaroGame game = new Main.CaroGame(3);

        // Make moves to create a draw scenario
        game.play(0, 0);
        game.play(0, 1);
        game.play(0, 2);
        game.play(1, 0);
        game.play(2, 0);
        game.play(1, 2);
        game.play(2, 2);
        game.play(2, 1);
        game.play(1, 1);

        // Verify the state after the final move
        assertNull(game.getWinner());
        assertTrue(game.isDraw());
        assertEquals(9, game.getHistorySize());
    }
}