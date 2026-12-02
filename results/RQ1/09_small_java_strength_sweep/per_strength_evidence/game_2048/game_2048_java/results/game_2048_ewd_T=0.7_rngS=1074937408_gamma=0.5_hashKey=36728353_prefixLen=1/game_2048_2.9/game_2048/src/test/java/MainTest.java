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
        int[][] board = game.getBoard();
        int score = game.getScore();

        int nonZeroTilesCount = 0;
        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "Initial state must have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score must be zero.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] board = new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(board, false);

        boolean moved = game.move(Main.Direction.LEFT);
        int newScore = game.getScore();
        int[][] newBoard = game.getBoard();

        assertTrue(moved, "Move left must change the board when possible.");

        int[] expectedFirstRow = new int[]{4, 2, 0, 0};
        int[] firstRow = newBoard[0];

        assertTrue(Arrays.equals(expectedFirstRow, firstRow), "Incorrect board state after move left.");
        assertEquals(4, newScore, "Incorrect score after move left.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] board = new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(board, true);

        boolean moved = game.move(Main.Direction.LEFT);
        int newScore = game.getScore();
        int[][] newBoard = game.getBoard();

        assertFalse(moved, "Move left must not change the board when it's a no-op.");
        assertEquals(0, newScore, "Score must not change during a no-op move.");

        int[] expectedFirstRow = new int[]{2, 0, 0, 0};
        int[] firstRow = newBoard[0];

        assertTrue(Arrays.equals(expectedFirstRow, firstRow), "Board must remain unchanged during a no-op move.");
    }

    @Test
    public void testWinDetection() {
        int[][] board = new int[][]{
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(board, false);

        boolean isWon = game.isWon();

        assertTrue(isWon, "Win condition must be met when a tile reaches 2048.");
    }
}