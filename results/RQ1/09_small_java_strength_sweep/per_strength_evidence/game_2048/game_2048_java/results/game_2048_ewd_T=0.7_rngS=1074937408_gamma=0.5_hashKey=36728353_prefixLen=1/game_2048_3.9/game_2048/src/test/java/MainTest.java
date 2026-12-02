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
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount); // Exactly two non-zero tiles
        assertEquals(0, score); // Score is 0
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

        boolean boardChanged = game.move(Main.Direction.LEFT);
        int[][] afterMoveBoard = game.getBoard();
        int score = game.getScore();

        assertTrue(boardChanged);
        assertArrayEquals(new int[]{4, 2, 0, 0}, afterMoveBoard[0]);
        assertEquals(4, score); // score should be increased by 4 due to merge of 2 + 2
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

        boolean boardChanged = game.move(Main.Direction.LEFT);
        int[][] afterMoveBoard = game.getBoard();
        int score = game.getScore();

        assertFalse(boardChanged);
        assertArrayEquals(new int[]{2, 0, 0, 0}, afterMoveBoard[0]);
        assertEquals(0, score); // score should remain unchanged as no tiles were merged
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

        assertTrue(isWon);
    }
}