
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
        // A01, A02, A04, A05
        assertEquals(0, game.getScore(), "Initial score should be 0");
        int[][] board = game.getBoard();
        assertNotNull(board, "Board should not be null");
        assertEquals(4, board.length, "Board should have 4 rows");
        assertEquals(4, board[0].length, "Board should have 4 columns");

        // Check that there are exactly two non-zero tiles
        int nonZeroTiles = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTiles++;
                }
            }
        }
        assertEquals(2, nonZeroTiles, "There should be exactly two non-zero tiles on the initial board");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02, A10, A08, A04, A05
        // Setup a board where a single move can merge two tiles with no double merges
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic results

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should return true if the board changes");

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match expected after a single merge move to the left");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging two tiles with value 2");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02, A10, A08, A04, A05
        // Setup a board where a move is a no-op
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true); // Enable spawn for deterministic results

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should return false if the board does not change");

        // Since score does not change on a no-op, it should remain 0
        assertEquals(0, game.getScore(), "Score should remain 0 on a no-op move");

        // Since no move was made, board should remain the same
        assertArrayEquals(fixtureBoard, game.getBoard(), "Board should remain unchanged on a no-op move");
    }

    @Test
    public void testWinDetection() {
        // A02, A10, A06
        // Setup a board where there is a 2048 tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic results

        assertTrue(game.isWon(), "isWon() should return true if there is a 2048 tile on the board");
    }
}