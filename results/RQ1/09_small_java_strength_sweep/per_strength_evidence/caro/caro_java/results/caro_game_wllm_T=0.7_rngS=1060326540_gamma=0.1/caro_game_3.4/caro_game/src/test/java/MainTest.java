
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.CaroGame caroGame;

    @BeforeEach
    public void setUp() {
        caroGame = new Main.CaroGame(10);
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: new Main.CaroGame(10)
        // Calls: play(0,0) -> true; play(1,0) -> true; play(0,1) -> true; play(1,1) -> true; play(0,2) -> true; play(1,2) -> true; play(0,3) -> true; play(1,3) -> true; play(0,4) -> true
        // Expected: getWinner() == Character.valueOf('X'); isDraw() == false; getHistorySize() == 9; getCell(0,0)=='X', getCell(0,1)=='X', getCell(0,2)=='X', getCell(0,3)=='X', getCell(0,4)=='X'
        // Derivation: 'X' starts and alternates with 'O'; the sequence creates five horizontal 'X' stones at row 0, columns 0-4; five-in-a-row triggers a win for 'X' on the final move; history counts each successful move (9); not a draw; currentPlayer remains the mover after terminal move.

        assertTrue(caroGame.play(0, 0));  // X
        assertTrue(caroGame.play(1, 0));  // O
        assertTrue(caroGame.play(0, 1));  // X
        assertTrue(caroGame.play(1, 1));  // O
        assertTrue(caroGame.play(0, 2));  // X
        assertTrue(caroGame.play(1, 2));  // O
        assertTrue(caroGame.play(0, 3));  // X
        assertTrue(caroGame.play(1, 3));  // O
        assertTrue(caroGame.play(0, 4));  // X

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
        // Fixture: new Main.CaroGame(3)
        // Calls: play(0,0) -> true; play(0,0) -> false
        // Expected: getCurrentPlayer() == 'O'; getHistorySize() == 1; getCell(0,0) == 'X'; getWinner() == null
        // Derivation: First move legal, toggles to 'O'; second move invalid (occupied), returns false with no state changes; history unchanged, board cell remains 'X', no winner.

        caroGame = new Main.CaroGame(3);

        assertTrue(caroGame.play(0, 0));  // X
        assertFalse(caroGame.play(0, 0));  // O

        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertNull(caroGame.getWinner());
    }

    @Test
    public void testMainEntrypoint() {
        // Fixture: none
        // Calls: main(new String[0])
        // Expected: returns without exception; no observable persistent state assumed
        // Derivation: main is specified to perform no IO, no exit, and no persistent mutations.

        Main.main(new String[0]);
        // No expected assertions needed as the main method is required to return normally without any side effects.
    }
}