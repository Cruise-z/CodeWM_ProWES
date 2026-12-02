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

        int tileCount = 0;
        int score = game.getScore();

        for (int row = 0; row < Main.Game.BOARD_SIZE; ++row) {
            for (int col = 0; col < Main.Game.BOARD_SIZE; ++col) {
                if (board[row][col] != 0) {
                    ++tileCount;
                }
            }
        }

        assertTrue(tileCount == 2, "Initial state must have exactly two non-zero tiles.");
        assertTrue(score == 0, "Initial score must be 0.");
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

        assertTrue(game.move(Main.Direction.LEFT), "Move left must change board");

        int[][] afterMove = game.getBoard();

        int tileCountAfterMerge = 0;

        int scoreAfterMerge = game.getScore();

        int correctBoardValues[][];
        correctBoardValues = new int[][]{
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        boolean isCorrectBoardValues = Arrays.deepEquals(afterMove, correctBoardValues);

        assertTrue(tileCountAfterMerge == 3, "Single-merge rule: after move with two 2 tiles into one 4 tile.");
        assertTrue(scoreAfterMerge == 4, "Single-merge rule: after merge of two 2 tiles into one 4 tile.");
        assertTrue(isCorrectBoardValues, "Single-merge rule: after move with two 2 tiles into one 4 tile.");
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

        assertFalse(game.move(Main.Direction.LEFT), "Move left must not change board");

        int[][] afterMove = game.getBoard();

        int tileCountAfterNoOp = 0;

        int scoreAfterNoOp = game.getScore();

        int correctBoardValues[][];
        correctBoardValues = new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        boolean isCorrectBoardValues = Arrays.deepEquals(afterMove, correctBoardValues);

        assertTrue(tileCountAfterNoOp == 1, "No move must not change number of non-zero tiles on board.");
        assertTrue(scoreAfterNoOp == 0, "No move must not change the score.");
        assertTrue(isCorrectBoardValues, "No move must not change board content.");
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

        assertTrue(game.isWon(), "Winning state with a tile >= 2048 should be correctly detected.");
    }
}