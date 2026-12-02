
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
        // No assertions needed as the method should simply exit cleanly
    }

    @Test
    public void testRowWinHorizontally() {
        // A02, A05, A06, A07, A09, A08
        // Make nine interleaved plays to form a horizontal line for 'X'

        // Moves by Player 'X': (0,0), (0,1), (0,2), (0,3), (0,4)
        assertTrue(game10x10.play(0, 0));
        assertFalse(game10x10.play(0, 0));  // Duplicate move
        assertTrue(game10x10.play(0, 1));
        assertFalse(game10x10.play(0, 1));  // Duplicate move
        assertTrue(game10x10.play(0, 2));
        assertFalse(game10x10.play(0, 2));  // Duplicate move
        assertTrue(game10x10.play(0, 3));
        assertFalse(game10x10.play(0, 3));  // Duplicate move
        assertTrue(game10x10.play(0, 4));

        // Moves by Player 'O' to prevent a win on subsequent turns
        assertTrue(game10x10.play(1, 0));
        assertTrue(game10x10.play(1, 1));
        assertTrue(game10x10.play(1, 2));
        assertTrue(game10x10.play(1, 3));

        // Verify the game state: 'X' wins, it's a draw, there were nine successful moves, and the winning row is correct
        assertEquals(Character.valueOf('X'), game10x10.getWinner(), "Expected 'X' as the winner.");
        assertFalse(game10x10.isDraw(), "Expected no draw condition.");
        assertEquals(9, game10x10.getHistorySize(), "Expected nine successful moves to be recorded.");
        assertEquals('X', game10x10.getCell(0, 0), "Expected 'X' at cell (0, 0).");
        assertEquals('X', game10x10.getCell(0, 1), "Expected 'X' at cell (0, 1).");
        assertEquals('X', game10x10.getCell(0, 2), "Expected 'X' at cell (0, 2).");
        assertEquals('X', game10x10.getCell(0, 3), "Expected 'X' at cell (0, 3).");
        assertEquals('X', game10x10.getCell(0, 4), "Expected 'X' at cell (0, 4).");
    }

    @Test
    public void testInvalidMoveInvariance() {
        // A02, A05, A04, A09, A08, A06

        // Make a legal move and then a repeated (invalid) move
        assertTrue(game3x3.play(0, 0), "First move (0,0) should be legal for 'X'.");
        assertFalse(game3x3.play(0, 0), "Second move (0,0) should be illegal.");

        // Verify the game state: 'O' is the current player, there was one successful move
        assertEquals('O', game3x3.getCurrentPlayer(), "Expected 'O' as the current player due to invalid second move attempt.");
        assertEquals(1, game3x3.getHistorySize(), "Expected only one successful move to be recorded.");
        assertEquals('X', game3x3.getCell(0, 0), "Expected 'X' at cell (0, 0) after first move.");

        // Verify no winner and the game isn't drawn yet
        assertNull(game3x3.getWinner(), "No winner expected after first move (0,0) followed by invalid second move (0,0).");
        assertFalse(game3x3.isDraw(), "No draw condition should be present as the board is not filled.");
    }
}