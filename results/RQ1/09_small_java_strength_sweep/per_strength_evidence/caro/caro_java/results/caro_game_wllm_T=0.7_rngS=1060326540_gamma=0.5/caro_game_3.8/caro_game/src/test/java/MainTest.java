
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
        // A02, A05, A06, A07, A09, A08
        // Perform the moves as per the test vector
        assertTrue(game10x10.play(0, 0));  // 'X' moves to (0,0)
        assertTrue(game10x10.play(1, 0));  // 'O' moves to (1,0)
        assertTrue(game10x10.play(0, 1));  // 'X' moves to (0,1)
        assertTrue(game10x10.play(1, 1));  // 'O' moves to (1,1)
        assertTrue(game10x10.play(0, 2));  // 'X' moves to (0,2)
        assertTrue(game10x10.play(1, 2));  // 'O' moves to (1,2)
        assertTrue(game10x10.play(0, 3));  // 'X' moves to (0,3)
        assertTrue(game10x10.play(1, 3));  // 'O' moves to (1,3)
        assertTrue(game10x10.play(0, 4));  // 'X' moves to (0,4)

        // Validate expectations
        assertEquals(Character.valueOf('X'), game10x10.getWinner()); // 'X' wins
        assertFalse(game10x10.isDraw()); // Not a draw
        assertEquals(9, game10x10.getHistorySize()); // 9 successful moves

        // Check the board state for 'X' stones in row 0, cols 0-4
        for (int col = 0; col < 5; col++) {
            assertEquals('X', game10x10.getCell(0, col));
        }
    }

    @Test
    public void testInvalidMoveInvariance() {
        // A02, A05, A04, A09, A08, A06
        // Perform the moves as per the test vector
        assertTrue(game3x3.play(0, 0));  // 'X' moves to (0,0), valid move
        assertFalse(game3x3.play(0, 0));  // 'O' tries to move to (0,0), invalid move

        // Validate expectations
        assertEquals('O', game3x3.getCurrentPlayer()); // Current player remains 'O'
        assertEquals(1, game3x3.getHistorySize()); // History size is still 1
        assertEquals('X', game3x3.getCell(0, 0));  // Cell (0,0) remains 'X'
        assertNull(game3x3.getWinner()); // No winner yet
    }

    @Test
    public void testMainEntrypoint() {
        // A01
        // Call the main method without any arguments
        Main.main(new String[0]);

        // No assertions needed as the method should return without exceptions or side effects
    }
}