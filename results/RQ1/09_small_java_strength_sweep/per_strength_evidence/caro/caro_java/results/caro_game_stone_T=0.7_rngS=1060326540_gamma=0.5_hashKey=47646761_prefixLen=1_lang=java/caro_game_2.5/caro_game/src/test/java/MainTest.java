import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None
        // Calls: Main.main(new String[0])
        // Expected: main returns without exception; no observable persistent state assumed
        // Derivation: main is specified to perform no IO, no exit, and no persistent mutations.
        Main.main(new String[0]);
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: new Main.CaroGame(10)
        Main.CaroGame caroGame = new Main.CaroGame(10);

        // Calls: play(0,0) -> true; play(1,0) -> true; play(0,1) -> true; play(1,1) -> true; play(0,2) -> true; play(1,2) -> true; play(0,3) -> true; play(1,3) -> true; play(0,4) -> true
        boolean result1 = caroGame.play(0, 0);
        assertTrue(result1);
        boolean result2 = caroGame.play(1, 0);
        assertTrue(result2);
        boolean result3 = caroGame.play(0, 1);
        assertTrue(result3);
        boolean result4 = caroGame.play(1, 1);
        assertTrue(result4);
        boolean result5 = caroGame.play(0, 2);
        assertTrue(result5);
        boolean result6 = caroGame.play(1, 2);
        assertTrue(result6);
        boolean result7 = caroGame.play(0, 3);
        assertTrue(result7);
        boolean result8 = caroGame.play(1, 3);
        assertTrue(result8);
        boolean result9 = caroGame.play(0, 4);
        assertTrue(result9);

        // Expected: getWinner() == Character.valueOf('X'); isDraw() == false; getHistorySize() == 9; getCell(0,0)=='X', getCell(0,1)=='X', getCell(0,2)=='X', getCell(0,3)=='X', getCell(0,4)=='X'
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
        Main.CaroGame caroGame = new Main.CaroGame(3);

        // Calls: play(0,0) -> true; play(0,0) -> false
        boolean result1 = caroGame.play(0, 0);
        assertTrue(result1);
        boolean result2 = caroGame.play(0, 0);
        assertFalse(result2);

        // Expected: getCurrentPlayer() == 'O'; getHistorySize() == 1; getCell(0,0) == 'X'; getWinner() == null
        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertNull(caroGame.getWinner());
    }
}