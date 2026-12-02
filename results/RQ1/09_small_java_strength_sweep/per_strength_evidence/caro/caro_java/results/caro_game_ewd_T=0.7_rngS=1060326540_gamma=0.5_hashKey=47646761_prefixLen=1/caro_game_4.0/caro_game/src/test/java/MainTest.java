
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None, Main.main does not interact with the external world
        // Calls: Main.main(new String[0])
        // Expected: Main.main completes without exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: New game on a 10x10 board
        Main.CaroGame caroGame = new Main.CaroGame(10);

        // Calls: Play a series of interleaved moves
        assertTrue(caroGame.play(0, 0));  // X
        assertTrue(caroGame.play(1, 0));  // O
        assertTrue(caroGame.play(0, 1));  // X
        assertTrue(caroGame.play(1, 1));  // O
        assertTrue(caroGame.play(0, 2));  // X
        assertTrue(caroGame.play(1, 2));  // O
        assertTrue(caroGame.play(0, 3));  // X
        assertTrue(caroGame.play(1, 3));  // O
        assertTrue(caroGame.play(0, 4));  // X

        // Expected results: 'X' wins horizontally at the top-left
        assertEquals(Character.valueOf('X'), caroGame.getWinner());
        assertFalse(caroGame.isDraw());
        assertEquals(9, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals('X', caroGame.getCell(0, 1));
        assertEquals('X', caroGame.getCell(0, 2));
        assertEquals('X', caroGame.getCell(0, 3));
        assertEquals('X', caroGame.getCell(0, 4));
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Fixture: New game on a 3x3 board
        Main.CaroGame caroGame = new Main.CaroGame(3);

        // Calls: Play a legal move followed by an illegal move in the same spot
        assertTrue(caroGame.play(0, 0));  // X places stone
        assertFalse(caroGame.play(0, 0)); // O attempts same spot, invalid move

        // Expected results: State unchanged, player does not switch, winner is still null
        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertNull(caroGame.getWinner());
    }
}