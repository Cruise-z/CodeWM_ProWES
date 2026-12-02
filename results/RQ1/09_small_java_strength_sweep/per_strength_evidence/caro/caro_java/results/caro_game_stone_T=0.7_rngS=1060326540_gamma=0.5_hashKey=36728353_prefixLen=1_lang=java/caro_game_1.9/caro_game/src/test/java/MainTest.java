import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);
        
        assertTrue(game.play(0, 0)); // 'X'
        assertTrue(game.play(1, 0)); // 'O'
        assertTrue(game.play(0, 1)); // 'X'
        assertTrue(game.play(1, 1)); // 'O'
        assertTrue(game.play(0, 2)); // 'X'
        assertTrue(game.play(1, 2)); // 'O'
        assertTrue(game.play(0, 3)); // 'X'
        assertTrue(game.play(1, 3)); // 'O'
        assertTrue(game.play(0, 4)); // 'X'
        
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
        
        assertTrue(game.play(0, 0)); // 'X'
        assertFalse(game.play(0, 0)); // 'O' tries to play on an occupied cell
        
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]); // No-op demonstration; may run a no-op demonstration; leaves no persistent global state.
        // No assertion needed as the function is expected to return normally without exception
    }
}