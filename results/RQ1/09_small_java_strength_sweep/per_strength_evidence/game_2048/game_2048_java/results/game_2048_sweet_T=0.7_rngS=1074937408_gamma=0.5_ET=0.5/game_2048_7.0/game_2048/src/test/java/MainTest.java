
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
        // Main.main does not leave any state for testing, so we focus on Game initialization
        int[][] board = game.getBoard();
        int zeroCount = 0;
        int nonZeroCount = 0;

        for (int[] row : board) {
            for (int num : row) {
                if (num == 0) {
                    zeroCount++;
                } else {
                    nonZeroCount++;
                }
            }
        }

        assertEquals(14, zeroCount, "There should be exactly 14 zero cells initially.");
        assertEquals(2, nonZeroCount, "There should be exactly 2 non-zero cells initially.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a known board state with no spawn enabled
        game.setBoardFixture(new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Perform a move
        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should return true since the board changes.");

        // Verify the board state post-move
        int[][] expectedBoard = new int[][]{
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board should be [4, 2, 0, 0] after LEFT move.");

        // Verify the score post-move
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging two 2s.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a known board state with spawn enabled
        game.setBoardFixture(new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, true);

        // Perform a no-op move
        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should return false since the board does not change.");

        // Verify the board state post-move
        int[][] expectedBoard = new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board should remain [2, 0, 0, 0] after LEFT move.");

        // Verify the score post-move
        assertEquals(0, game.getScore(), "Score should remain 0 since no tiles were merged.");
    }

    @Test
    public void testWinDetection() {
        // Setup a known board state with win condition
        game.setBoardFixture(new int[][]{
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        }, false);

        // Check for win condition
        assertTrue(game.isWon(), "isWon() should return true when there is a 2048 tile.");
    }
}