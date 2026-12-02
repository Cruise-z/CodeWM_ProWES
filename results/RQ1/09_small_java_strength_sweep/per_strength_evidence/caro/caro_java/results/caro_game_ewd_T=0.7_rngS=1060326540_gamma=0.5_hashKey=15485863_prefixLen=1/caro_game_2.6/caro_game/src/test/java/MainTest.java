import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.CaroGame caroGame;

    @BeforeEach
    public void setUp() {
        caroGame = new Main.CaroGame(10);
    }

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // No-op demonstration; ensure it runs without exceptions
    }

    @Test
    public void testRowWinHorizontally() {
        assertTrue(caroGame.play(0, 0)); // X plays (0,0)
        assertTrue(caroGame.play(1, 0)); // O plays (1,0)
        assertTrue(caroGame.play(0, 1)); // X plays (0,1)
        assertTrue(caroGame.play(1, 1)); // O plays (1,1)
        assertTrue(caroGame.play(0, 2)); // X plays (0,2)
        assertTrue(caroGame.play(1, 2)); // O plays (1,2)
        assertTrue(caroGame.play(0, 3)); // X plays (0,3)
        assertTrue(caroGame.play(1, 3)); // O plays (1,3)
        assertTrue(caroGame.play(0, 4)); // X plays (0,4)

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
        caroGame = new Main.CaroGame(3);

        assertTrue(caroGame.play(0, 0)); // X plays (0,0)
        assertFalse(caroGame.play(0, 0)); // O tries to play (0,0) again, should fail

        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals(null, caroGame.getWinner());
    }

    @Test
    public void testBoardInitializationAndReset() {
        assertEquals(10, caroGame.getSize());
        assertEquals('X', caroGame.getCurrentPlayer());
        assertEquals(null, caroGame.getWinner());
        assertFalse(caroGame.isDraw());
        assertEquals(' ', caroGame.getCell(0, 0));
        assertEquals(0, caroGame.getHistorySize());

        caroGame.reset();

        assertEquals(10, caroGame.getSize());
        assertEquals('X', caroGame.getCurrentPlayer());
        assertEquals(null, caroGame.getWinner());
        assertFalse(caroGame.isDraw());
        assertEquals(' ', caroGame.getCell(0, 0));
        assertEquals(0, caroGame.getHistorySize());
    }

    @Test
    public void testIllegalMoveBounds() {
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.play(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.play(10, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.play(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.play(0, 10));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(10, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, 10));
    }

    @Test
    public void testBoardFullDraw() {
        int boardSize = 3;
        caroGame = new Main.CaroGame(boardSize);

        // Fill the board with X's and O's but no winner
        assertTrue(caroGame.play(0, 0)); // X plays (0,0)
        assertTrue(caroGame.play(1, 0)); // O plays (1,0)
        assertTrue(caroGame.play(2, 0)); // X plays (2,0)
        assertTrue(caroGame.play(0, 1)); // O plays (0,1)
        assertTrue(caroGame.play(1, 1)); // X plays (1,1)
        assertTrue(caroGame.play(2, 1)); // O plays (2,1)
        assertTrue(caroGame.play(0, 2)); // X plays (0,2)
        assertTrue(caroGame.play(1, 2)); // O plays (1,2)

        assertFalse(caroGame.play(2, 2)); // X cannot play here as it's already O's turn and board is full
        assertTrue(caroGame.play(2, 2)); // O plays (2,2)

        assertEquals(null, caroGame.getWinner());
        assertTrue(caroGame.isDraw());
        assertEquals(boardSize * boardSize, caroGame.getHistorySize());
    }
}