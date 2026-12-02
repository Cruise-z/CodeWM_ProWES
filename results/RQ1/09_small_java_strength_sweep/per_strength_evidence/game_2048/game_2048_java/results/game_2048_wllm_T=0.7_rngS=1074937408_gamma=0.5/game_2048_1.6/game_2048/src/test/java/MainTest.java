
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // Main.main does not affect game state directly, so we just ensure the game initializes correctly.
        assertEquals(0, game.getScore(), "Initial score should be 0");
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles in the initial state");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a board fixture with a single row that can be merged left
        game.setBoardFixture(new int[][] {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false); // Disable spawn

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should return true if the board changed");
        int[][] board = game.getBoard();
        assertEquals(4, board[0][0], "First tile should be 4 after merging");
        assertEquals(2, board[0][1], "Second tile should be 2 after merging");
        assertEquals(0, board[0][2], "Third tile should be 0 after merging");
        assertEquals(0, board[0][3], "Fourth tile should be 0 after merging");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a board fixture with a single row that cannot be merged left
        game.setBoardFixture(new int[][] {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, true); // Enable spawn

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should return false if no tiles move");
        int[][] board = game.getBoard();
        assertEquals(2, board[0][0], "First tile should remain 2 after no-op move");
        assertEquals(0, board[0][1], "Second tile should remain 0 after no-op move");
        assertEquals(0, board[0][2], "Third tile should remain 0 after no-op move");
        assertEquals(0, board[0][3], "Fourth tile should remain 0 after no-op move");
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move");
    }

    @Test
    public void testWinDetection() {
        // Set up a board fixture with a 2048 tile
        game.setBoardFixture(new int[][] {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 2048}
        }, false); // Disable spawn

        assertTrue(game.isWon(), "isWon() should return true if there is a 2048 tile on the board");
    }
}