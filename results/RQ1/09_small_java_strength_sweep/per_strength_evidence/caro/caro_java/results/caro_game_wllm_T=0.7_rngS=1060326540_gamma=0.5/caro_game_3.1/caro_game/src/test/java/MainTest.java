
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class MainTest {
    private Main.CaroGame game10x10;
    private Main.CaroGame game3x3;

    @BeforeEach
    public void setUp() {
        // Initialize a 10x10 and a 3x3 CaroGame instance before each test.
        game10x10 = new Main.CaroGame(10);
        game3x3 = new Main.CaroGame(3);
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: new Main.CaroGame(10)
        // Calls: play(0,0) -> true; play(1,0) -> true; play(0,1) -> true; play(1,1) -> true; play(0,2) -> true; play(1,2) -> true; play(0,3) -> true; play(1,3) -> true; play(0,4) -> true
        assertTrue(game10x10.play(0, 0));  // 'X' moves to (0,0)
        assertTrue(game10x10.play(1, 0));  // 'O' moves to (1,0)
        assertTrue(game10x10.play(0, 1));  // 'X' moves to (0,1)
        assertTrue(game10x10.play(1, 1));  // 'O' moves to (1,1)
        assertTrue(game10x10.play(0, 2));  // 'X' moves to (0,2)
        assertTrue(game10x10.play(1, 2));  // 'O' moves to (1,2)
        assertTrue(game10x10.play(0, 3));  // 'X' moves to (0,3)
        assertTrue(game10x10.play(1, 3));  // 'O' moves to (1,3)
        assertTrue(game10x10.play(0, 4));  // 'X' moves to (0,4)

        // Expected: getWinner() == Character.valueOf('X'); isDraw() == false; getHistorySize() == 9; getCell(0,0)=='X', getCell(0,1)=='X', getCell(0,2)=='X', getCell(0,3)=='X', getCell(0,4)=='X'
        assertEquals(Character.valueOf('X'), game10x10.getWinner());
        assertFalse(game10x10.isDraw());
        assertEquals(9, game10x10.getHistorySize());
        assertEquals('X', game10x10.getCell(0, 0));
        assertEquals('X', game10x10.getCell(0, 1));
        assertEquals('X', game10x10.getCell(0, 2));
        assertEquals('X', game10x10.getCell(0, 3));
        assertEquals('X', game10x10.getCell(0, 4));
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Fixture: new Main.CaroGame(3)
        // Calls: play(0,0) -> true; play(0,0) -> false
        assertTrue(game3x3.play(0, 0));  // 'X' moves to (0,0)

        // Expected: getCurrentPlayer() == 'O'; getHistorySize() == 1; getCell(0,0) == 'X'; getWinner() == null
        assertFalse(game3x3.play(0, 0));  // 'O' tries to move to (0,0) which is already occupied
        assertEquals('O', game3x3.getCurrentPlayer());
        assertEquals(1, game3x3.getHistorySize());
        assertEquals('X', game3x3.getCell(0, 0));
        assertNull(game3x3.getWinner());
    }

    @Test
    public void testMainEntrypoint() {
        // Fixture: none
        // Calls: main(new String[0])
        // Expected: returns without exception; no observable persistent state assumed
        Main.main(new String[0]);  // No-op, should return without any issues
    }
}