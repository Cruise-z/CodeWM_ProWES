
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
        // Setup: No special setup needed as the game instances are already created.
        
        // Actions: Make nine interleaved plays resulting in a horizontal win for 'X'.
        assertTrue(game10x10.play(0, 0));  // 'X' moves to (0,0)
        assertTrue(game10x10.play(1, 0));  // 'O' moves to (1,0)
        assertTrue(game10x10.play(0, 1));  // 'X' moves to (0,1)
        assertTrue(game10x10.play(1, 1));  // 'O' moves to (1,1)
        assertTrue(game10x10.play(0, 2));  // 'X' moves to (0,2)
        assertTrue(game10x10.play(1, 2));  // 'O' moves to (1,2)
        assertTrue(game10x10.play(0, 3));  // 'X' moves to (0,3)
        assertTrue(game10x10.play(1, 3));  // 'O' moves to (1,3)
        assertTrue(game10x10.play(0, 4));  // 'X' moves to (0,4)

        // Expected: Winner should be 'X', game not a draw, history size is 9, and cells (0,0) to (0,4) should be 'X'.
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
        // Setup: No special setup needed as the game instances are already created.

        // Actions: Make two plays where the second play is invalid because the cell is occupied.
        assertTrue(game3x3.play(0, 0));  // 'X' moves to (0,0)
        assertFalse(game3x3.play(0, 0));  // 'O' tries to move to the already occupied (0,0)

        // Expected: Current player should remain 'O', history size is 1, cell (0,0) should be 'X', and no winner.
        assertEquals('O', game3x3.getCurrentPlayer());
        assertEquals(1, game3x3.getHistorySize());
        assertEquals('X', game3x3.getCell(0, 0));
        assertNull(game3x3.getWinner());
    }

    @Test
    public void testMainEntrypoint() {
        // Setup: No special setup needed.

        // Actions: Call the main entry point of the program.
        Main.main(new String[]{});  // No arguments passed

        // Expected: No exception should be thrown, and the method should return without side effects.
        // Since there's no output or side effect to verify, we simply assert true if no exceptions occur.
        assertTrue(true, "Main method should return without exceptions");
    }
}