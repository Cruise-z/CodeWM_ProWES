import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.CaroGame caroGame;

    @BeforeEach
    void setUp() {
        caroGame = new Main.CaroGame(3);
    }

    @Test
    void testMainEntrypoint() {
        Main.main(new String[0]);
        // No exception and no observable side effects
    }

    @Test
    void testInvalidMoveInvariance() {
        assertTrue(caroGame.play(0, 0));  // First legal move for 'X'
        assertFalse(caroGame.play(0, 0)); // Second move to occupied cell
        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertFalse(caroGame.isDraw());
        assertFalse(Boolean.TRUE.equals(caroGame.getWinner()));
    }

    @Test
    void testRowWinHorizontally() {
        caroGame = new Main.CaroGame(10);
        
        assertTrue(caroGame.play(0, 0));  // 'X'
        assertTrue(caroGame.play(1, 0));  // 'O'
        assertTrue(caroGame.play(0, 1));  // 'X'
        assertTrue(caroGame.play(1, 1));  // 'O'
        assertTrue(caroGame.play(0, 2));  // 'X'
        assertTrue(caroGame.play(1, 2));  // 'O'
        assertTrue(caroGame.play(0, 3));  // 'X'
        assertTrue(caroGame.play(1, 3));  // 'O'
        assertTrue(caroGame.play(0, 4));  // 'X'

        assertEquals(Character.valueOf('X'), caroGame.getWinner());
        assertFalse(caroGame.isDraw());
        assertEquals(9, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals('X', caroGame.getCell(0, 1));
        assertEquals('X', caroGame.getCell(0, 2));
        assertEquals('X', caroGame.getCell(0, 3));
        assertEquals('X', caroGame.getCell(0, 4));
    }
}