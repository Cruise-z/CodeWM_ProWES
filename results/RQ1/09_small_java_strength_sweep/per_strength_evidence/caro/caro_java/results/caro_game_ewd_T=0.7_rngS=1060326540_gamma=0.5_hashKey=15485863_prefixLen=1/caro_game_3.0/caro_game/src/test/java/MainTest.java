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
        Main.CaroGame smallGame = new Main.CaroGame(3);

        assertTrue(smallGame.play(0, 0));
        assertFalse(smallGame.play(0, 0));

        assertEquals('O', smallGame.getCurrentPlayer());
        assertEquals(1, smallGame.getHistorySize());
        assertEquals('X', smallGame.getCell(0, 0));
        assertEquals(null, smallGame.getWinner());
    }

    @Test
    public void testBoundsChecking() {
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(10, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, 10));
    }

    @Test
    public void testResetFunctionality() {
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
    public void testBoardFullDraw() {
        int size = 3;
        Main.CaroGame smallGame = new Main.CaroGame(size);

        assertTrue(smallGame.play(0, 0)); // X
        assertTrue(smallGame.play(1, 0)); // O
        assertTrue(smallGame.play(0, 1)); // X
        assertTrue(smallGame.play(1, 1)); // O
        assertTrue(smallGame.play(2, 0)); // X
        assertTrue(smallGame.play(0, 2)); // O
        assertTrue(smallGame.play(1, 2)); // X
        assertTrue(smallGame.play(2, 1)); // O
        assertTrue(smallGame.play(2, 2)); // X

        assertFalse(smallGame.getWinner().equals(Character.valueOf('X')));
        assertFalse(smallGame.getWinner().equals(Character.valueOf('O')));
        assertTrue(smallGame.isDraw());
        assertEquals(size * size, smallGame.getHistorySize());
    }

    @Test
    public void testAlternatePlayer() {
        assertTrue(caroGame.play(0, 0)); // X plays first
        assertEquals('O', caroGame.getCurrentPlayer()); // Now it's O's turn

        assertTrue(caroGame.play(1, 0)); // O plays next
        assertEquals('X', caroGame.getCurrentPlayer()); // Now it's X's turn again

        assertTrue(caroGame.play(2, 0)); // X plays next
        assertEquals('O', caroGame.getCurrentPlayer()); // Now it's O's turn again
    }

    @Test
    public void testPlayAfterTerminal() {
        assertTrue(caroGame.play(0, 0)); // X plays first
        assertTrue(caroGame.play(1, 0)); // O plays next
        assertTrue(caroGame.play(0, 1)); // X plays next
        assertTrue(caroGame.play(1, 1)); // O plays next
        assertTrue(caroGame.play(0, 2)); // X plays next
        assertTrue(caroGame.play(1, 2)); // O plays next
        assertTrue(caroGame.play(0, 3)); // X plays next
        assertTrue(caroGame.play(1, 3)); // O plays next
        assertTrue(caroGame.play(0, 4)); // X wins

        assertEquals('X', caroGame.getCurrentPlayer()); // X remains as the mover after winning
        assertFalse(caroGame.play(2, 2)); // Cannot play after game is over
        assertEquals('X', caroGame.getCurrentPlayer()); // X remains as the mover after failed play attempt
        assertEquals('X', caroGame.getWinner()); // X remains as the winner
        assertFalse(caroGame.isDraw());
    }
}