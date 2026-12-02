import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Arrange & Act & Assert: Main.main should run without exception
        Main.main(new String[0]);
    }

    @Test
    public void testRowWinHorizontally() {
        // Arrange: Create a 10x10 board
        Main.CaroGame game = new Main.CaroGame(10);

        // Act & Assert: Interleaved moves resulting in a horizontal win for 'X'
        assertTrue(game.play(0, 0));
        assertTrue(game.play(1, 0));
        assertTrue(game.play(0, 1));
        assertTrue(game.play(1, 1));
        assertTrue(game.play(0, 2));
        assertTrue(game.play(1, 2));
        assertTrue(game.play(0, 3));
        assertTrue(game.play(1, 3));
        assertTrue(game.play(0, 4));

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
        // Arrange: Create a 3x3 board
        Main.CaroGame game = new Main.CaroGame(3);

        // Act & Assert: Second move to an occupied cell fails, state unchanged
        assertTrue(game.play(0, 0));
        assertFalse(game.play(0, 0));

        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }
}