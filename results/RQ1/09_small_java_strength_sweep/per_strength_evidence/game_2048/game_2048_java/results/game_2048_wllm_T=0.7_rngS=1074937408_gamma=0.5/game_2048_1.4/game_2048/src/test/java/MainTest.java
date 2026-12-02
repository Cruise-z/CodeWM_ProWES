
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
        }, false); // Disable spawn after move

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should change the board");
        int[][] expectedBoard = new int[][] {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match expected state after move LEFT");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging two tiles of value 2");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a board fixture with no possible move
        game.setBoardFixture(new int[][] {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, true); // Enable spawn after move

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should be a no-op");
        int[][] expectedBoard = new int[][] {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should remain unchanged after no-op move LEFT");
        assertEquals(0, game.getScore(), "Score should remain unchanged after no-op move LEFT");
    }

    @Test
    public void testWinDetection() {
        // Set up a board fixture with a 2048 tile
        game.setBoardFixture(new int[][] {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false); // Disable spawn after move

        assertTrue(game.isWon(), "isWon should return true when there is a 2048 tile");
    }
}