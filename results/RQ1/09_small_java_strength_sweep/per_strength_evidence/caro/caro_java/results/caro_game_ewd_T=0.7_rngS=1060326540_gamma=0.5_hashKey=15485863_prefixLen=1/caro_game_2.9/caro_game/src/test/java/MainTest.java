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
        // The main method should return normally without exceptions
    }

    @Test
    public void testRowWinHorizontally() {
        assertTrue(caroGame.play(0, 0));
        assertTrue(caroGame.play(1, 0));
        assertTrue(caroGame.play(0, 1));
        assertTrue(caroGame.play(1, 1));
        assertTrue(caroGame.play(0, 2));
        assertTrue(caroGame.play(1, 2));
        assertTrue(caroGame.play(0, 3));
        assertTrue(caroGame.play(1, 3));
        assertTrue(caroGame.play(0, 4));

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
        assertTrue(caroGame.play(0, 0));
        assertFalse(caroGame.play(0, 0));

        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals(null, caroGame.getWinner());
    }

    @Test
    public void testBoundsChecking() {
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(10, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, 10));
    }

    @Test
    public void testBoardReset() {
        assertTrue(caroGame.play(0, 0));
        assertTrue(caroGame.play(1, 0));
        assertTrue(caroGame.play(0, 1));
        assertTrue(caroGame.play(1, 1));
        assertTrue(caroGame.play(0, 2));
        assertTrue(caroGame.play(1, 2));
        assertTrue(caroGame.play(0, 3));
        assertTrue(caroGame.play(1, 3));
        assertTrue(caroGame.play(0, 4));
        assertEquals(Character.valueOf('X'), caroGame.getWinner());

        caroGame.reset();

        assertEquals('X', caroGame.getCurrentPlayer());
        assertEquals(null, caroGame.getWinner());
        assertFalse(caroGame.isDraw());
        assertEquals(0, caroGame.getHistorySize());
        assertEquals(' ', caroGame.getCell(0, 0));
        assertEquals(' ', caroGame.getCell(0, 1));
        assertEquals(' ', caroGame.getCell(0, 2));
        assertEquals(' ', caroGame.getCell(0, 3));
        assertEquals(' ', caroGame.getCell(0, 4));
    }

    @Test
    public void testPlayInvalidCoordinates() {
        assertFalse(caroGame.play(-1, 0));
        assertFalse(caroGame.play(10, 0));
        assertFalse(caroGame.play(0, -1));
        assertFalse(caroGame.play(0, 10));
        assertFalse(caroGame.play(Integer.MAX_VALUE, Integer.MAX_VALUE));
        assertFalse(caroGame.play(Integer.MIN_VALUE, Integer.MIN_VALUE));

        assertEquals('X', caroGame.getCurrentPlayer());
        assertEquals(0, caroGame.getHistorySize());
    }

    @Test
    public void testPlayAfterWin() {
        assertTrue(caroGame.play(0, 0));
        assertTrue(caroGame.play(1, 0));
        assertTrue(caroGame.play(0, 1));
        assertTrue(caroGame.play(1, 1));
        assertTrue(caroGame.play(0, 2));
        assertTrue(caroGame.play(1, 2));
        assertTrue(caroGame.play(0, 3));
        assertTrue(caroGame.play(1, 3));
        assertTrue(caroGame.play(0, 4));
        assertEquals(Character.valueOf('X'), caroGame.getWinner());

        assertFalse(caroGame.play(0, 5));
        assertFalse(caroGame.play(1, 5));

        assertEquals('X', caroGame.getCurrentPlayer());
        assertEquals(Character.valueOf('X'), caroGame.getWinner());
    }

    @Test
    public void testPlayAfterDraw() {
        // Fill the board with a mix of X's and O's until it's full without a winner
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                if ((row + col) % 2 == 0) {
                    caroGame.play(row, col);
                }
            }
        }

        // Place remaining O's
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                if ((row + col) % 2 != 0) {
                    caroGame.play(row, col);
                }
            }
        }

        assertTrue(caroGame.isDraw());
        assertFalse(caroGame.play(0, 0)); // Attempting to play after a draw should fail
        assertFalse(caroGame.play(1, 0));

        assertEquals('X', caroGame.getCurrentPlayer()); // Last player to play was X, so O would be the next player if it weren't for the draw condition
        assertTrue(caroGame.isDraw());
    }
}