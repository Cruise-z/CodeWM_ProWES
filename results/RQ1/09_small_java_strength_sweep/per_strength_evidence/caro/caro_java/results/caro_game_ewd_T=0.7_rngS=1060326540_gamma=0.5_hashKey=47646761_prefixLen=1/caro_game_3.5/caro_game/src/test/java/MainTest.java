
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None
        // Calls: Main.main(new String[0])
        // Expected: main returns without exception; no observable persistent state assumed
        // Derivation: main is specified to perform no IO, no exit, and no persistent mutations.
        try {
            Main.main(new String[0]);
        } catch (Exception e) {
            fail("Main.main did not return normally without exception", e);
        }
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: new Main.CaroGame(10)
        Main.CaroGame caroGame = new Main.CaroGame(10);

        // Calls: play(0,0) -> true; play(1,0) -> true; play(0,1) -> true; play(1,1) -> true; play(0,2) -> true; play(1,2) -> true; play(0,3) -> true; play(1,3) -> true; play(0,4) -> true
        boolean result1 = caroGame.play(0, 0);
        boolean result2 = caroGame.play(1, 0);
        boolean result3 = caroGame.play(0, 1);
        boolean result4 = caroGame.play(1, 1);
        boolean result5 = caroGame.play(0, 2);
        boolean result6 = caroGame.play(1, 2);
        boolean result7 = caroGame.play(0, 3);
        boolean result8 = caroGame.play(1, 3);
        boolean result9 = caroGame.play(0, 4);

        // Expected: getWinner() == Character.valueOf('X'); isDraw() == false; getHistorySize() == 9; getCell(0,0..4) == 'X'
        assertEquals(true, result1);
        assertEquals(true, result2);
        assertEquals(true, result3);
        assertEquals(true, result4);
        assertEquals(true, result5);
        assertEquals(true, result6);
        assertEquals(true, result7);
        assertEquals(true, result8);
        assertEquals(true, result9);
        assertEquals(Character.valueOf('X'), caroGame.getWinner());
        assertEquals(false, caroGame.isDraw());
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
        boolean result2 = caroGame.play(0, 0);

        // Expected: getCurrentPlayer() == 'O'; getHistorySize() == 1; getCell(0,0) == 'X'; getWinner() == null
        assertEquals(true, result1);
        assertEquals(false, result2);
        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertNull(caroGame.getWinner());
    }
}