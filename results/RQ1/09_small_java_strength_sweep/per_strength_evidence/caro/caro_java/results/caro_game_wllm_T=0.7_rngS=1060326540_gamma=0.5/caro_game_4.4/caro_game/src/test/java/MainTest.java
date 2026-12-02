
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class MainTest {
    private Main.CaroGame game10x10;
    private Main.CaroGame game3x3;

    @BeforeEach
    public void setUp() {
        // Initialize a 10x10 and a 3x3 CaroGame instance
        this.game10x10 = new Main.CaroGame(10);
        this.game3x3 = new Main.CaroGame(3);
    }

    @Test
    public void testMainEntrypoint() {
        // A01: Test that main returns without exceptions or side effects
        Main.main(new String[0]);
        // No assertions needed as the method should simply complete without errors
    }

    @Test
    public void testRowWinHorizontally() {
        // A02, A05, A06, A07, A09, A08
        // Place 'X' stones in a horizontal line to win on 10x10 board
        assertTrue(game10x10.play(0, 0));  // 'X' moves to (0,0)
        assertTrue(game10x10.play(1, 0));  // 'O' moves to (1,0)
        assertTrue(game10x10.play(0, 1));  // 'X' moves to (0,1)
        assertTrue(game10x10.play(1, 1));  // 'O' moves to (1,1)
        assertTrue(game10x10.play(0, 2));  // 'X' moves to (0,2)
        assertTrue(game10x10.play(1, 2));  // 'O' moves to (1,2)
        assertTrue(game10x10.play(0, 3));  // 'X' moves to (0,3)
        assertTrue(game10x10.play(1, 3));  // 'O' moves to (1,3)
        assertTrue(game10x10.play(0, 4));  // 'X' moves to (0,4)

        // Check the state of the game after the winning move
        assertEquals(Character.valueOf('X'), game10x10.getWinner()); // A06
        assertFalse(game10x10.isDraw()); // A07
        assertEquals(9, game10x10.getHistorySize()); // A09

        // Verify the winning row contains five 'X' stones
        for (int col = 0; col < 5; col++) {
            assertEquals('X', game10x10.getCell(0, col)); // A08
        }
    }

    @Test
    public void testInvalidMoveInvariance() {
        // A02, A05, A04, A09, A08, A06
        // Place a move and attempt an invalid second move
        assertTrue(game3x3.play(0, 0));  // 'X' moves to (0,0)

        // Verify the state of the game after the valid move
        assertEquals('X', game3x3.getCell(0, 0));  // A08
        assertEquals('O', game3x3.getCurrentPlayer()); // A04
        assertEquals(1, game3x3.getHistorySize()); // A09

        // Make another move to the same spot, which should be invalid
        assertFalse(game3x3.play(0, 0));  // 'O' tries to moves to (0,0) again (invalid)

        // Verify the state of the game has not changed
        assertEquals('X', game3x3.getCell(0, 0));  // A08
        assertEquals('O', game3x3.getCurrentPlayer()); // A04
        assertEquals(1, game3x3.getHistorySize()); // A09

        // Verify no winner is declared and the game continues
        assertNull(game3x3.getWinner()); // A06
    }
}