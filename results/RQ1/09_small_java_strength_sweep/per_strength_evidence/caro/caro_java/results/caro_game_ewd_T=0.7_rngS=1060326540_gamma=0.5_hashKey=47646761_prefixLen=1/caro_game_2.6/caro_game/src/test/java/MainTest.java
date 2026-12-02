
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
            fail("Main.main should not throw an exception", e);
        }
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: new Main.CaroGame(10)
        Main.CaroGame game = new Main.CaroGame(10);

        // Calls: play(0,0) -> true; play(1,0) -> true; play(0,1) -> true; play(1,1) -> true; play(0,2) -> true;
        //        play(1,2) -> true; play(0,3) -> true; play(1,3) -> true; play(0,4) -> true
        assertTrue(game.play(0, 0)); // X
        assertTrue(game.play(1, 0)); // O
        assertTrue(game.play(0, 1)); // X
        assertTrue(game.play(1, 1)); // O
        assertTrue(game.play(0, 2)); // X
        assertTrue(game.play(1, 2)); // O
        assertTrue(game.play(0, 3)); // X
        assertTrue(game.play(1, 3)); // O
        assertTrue(game.play(0, 4)); // X

        // Expected: getWinner() == Character.valueOf('X'); isDraw() == false;
        //           getHistorySize() == 9; getCell(0,0)=='X', getCell(0,1)=='X',
        //           getCell(0,2)=='X', getCell(0,3)=='X', getCell(0,4)=='X'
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
        // Fixture: new Main.CaroGame(3)
        Main.CaroGame game = new Main.CaroGame(3);

        // Calls: play(0,0) -> true; play(0,0) -> false
        assertTrue(game.play(0, 0)); // X

        // Second move is invalid
        assertFalse(game.play(0, 0)); // O

        // Expected: getCurrentPlayer() == 'O'; getHistorySize() == 1; getCell(0,0) == 'X'; winner == null
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }
}