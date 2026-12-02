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
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "Initial state must have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score must be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] board = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(board, false);

        boolean moved = game.move(Main.Direction.LEFT);
        board = game.getBoard();
        int score = game.getScore();

        assertTrue(moved, "Move left must change the board.");
        assertArrayEquals(new int[]{4, 2, 0, 0}, board[0], "First row should be [4, 2, 0, 0] after moving left.");
        assertEquals(4, score, "Score should be 4 after the merge.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] board = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(board, true);

        boolean moved = game.move(Main.Direction.LEFT);
        board = game.getBoard();
        int score = game.getScore();

        assertFalse(moved, "Move left must not change the board.");
        assertArrayEquals(new int[]{2, 0, 0, 0}, board[0], "First row should remain [2, 0, 0, 0] after moving left.");
        assertEquals(0, score, "Score should remain 0.");
    }

    @Test
    public void testWinDetection() {
        int[][] board = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(board, false);

        assertTrue(game.isWon(), "Win condition must be met when there is a tile value of 2048 on the board.");
    }
}