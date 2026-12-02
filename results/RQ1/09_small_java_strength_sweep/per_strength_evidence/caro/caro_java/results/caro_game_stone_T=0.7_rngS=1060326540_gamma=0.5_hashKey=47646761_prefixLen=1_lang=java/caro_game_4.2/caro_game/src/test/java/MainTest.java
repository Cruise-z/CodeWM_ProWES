import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None
        // Calls: Main.main(new String[0])
        // Expected: main returns without exception; no observable persistent state assumed
        // Derivation: Main.main is specified to perform no IO, no exit, and no persistent mutations.
        try {
            Main.main(new String[0]);
        } catch (Exception e) {
            fail("Main.main should return normally without exception", e);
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

        assertEquals(true, result1, "play(0, 0) should return true");
        assertEquals(true, result2, "play(1, 0) should return true");
        assertEquals(true, result3, "play(0, 1) should return true");
        assertEquals(true, result4, "play(1, 1) should return true");
        assertEquals(true, result5, "play(0, 2) should return true");
        assertEquals(true, result6, "play(1, 2) should return true");
        assertEquals(true, result7, "play(0, 3) should return true");
        assertEquals(true, result8, "play(1, 3) should return true");
        assertEquals(true, result9, "play(0, 4) should return true");

        // Expected: getWinner() == Character.valueOf('X'); isDraw() == false; getHistorySize() == 9; getCell(0,0..4) == 'X'
        assertEquals(Character.valueOf('X'), caroGame.getWinner(), "Winner should be 'X'");
        assertEquals(false, caroGame.isDraw(), "isDraw should be false");
        assertEquals(9, caroGame.getHistorySize(), "History size should be 9");
        assertEquals('X', caroGame.getCell(0, 0), "Cell (0, 0) should be 'X'");
        assertEquals('X', caroGame.getCell(0, 1), "Cell (0, 1) should be 'X'");
        assertEquals('X', caroGame.getCell(0, 2), "Cell (0, 2) should be 'X'");
        assertEquals('X', caroGame.getCell(0, 3), "Cell (0, 3) should be 'X'");
        assertEquals('X', caroGame.getCell(0, 4), "Cell (0, 4) should be 'X'");
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Fixture: new Main.CaroGame(3)
        Main.CaroGame caroGame = new Main.CaroGame(3);

        // Calls: play(0,0) -> true; play(0,0) -> false
        boolean result1 = caroGame.play(0, 0);
        boolean result2 = caroGame.play(0, 0);

        assertEquals(true, result1, "play(0, 0) should return true");
        assertEquals(false, result2, "Second play(0, 0) should return false");

        // Expected: getCurrentPlayer() == 'O'; getHistorySize() == 1; getCell(0,0) == 'X'; winner == null
        assertEquals('O', caroGame.getCurrentPlayer(), "Current player should be 'O'");
        assertEquals(1, caroGame.getHistorySize(), "History size should be 1");
        assertEquals('X', caroGame.getCell(0, 0), "Cell (0, 0) should be 'X'");
        assertNull(caroGame.getWinner(), "Winner should be null");
    }
}