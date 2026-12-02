import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] != 0) {
                    tileCount++;
                }
            }
        }

        assertEquals(2, tileCount, "Initial board does not have exactly two non-zero tiles");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isWon(), "Initial state cannot be won");
        assertFalse(game.isLost(), "Initial state cannot be lost if exactly two tiles are placed properly");

    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] initialBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);

        assertTrue(game.move(Main.Direction.LEFT), "Move left did not change board");

        int[][] afterMove = game.getBoard();

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertEquals(4, afterMove[0][0], "First tile should be 4");
        assertEquals(2, afterMove[0][1], "Second tile should be 2");
        assertTrue(compareBoards(afterMove, expectedBoard), "Unexpected board state after move left");
        assertEquals(4, game.getScore(), "Score should be 4");
        assertFalse(game.isWon(), "Should not be won yet after single merge");
        assertFalse(game.isLost(), "Should not be in lost state after single merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] initialBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, true);

        assertFalse(game.move(Main.Direction.LEFT), "Move left did not change board");

        int[][] afterMove = game.getBoard();

        assertTrue(compareBoards(afterMove, initialBoard), "Unexpected change in board during no-op");

        int initialScore = game.getScore();

        assertFalse(game.isWon(), "Should not be won after a no-op");

        assertFalse(game.isLost(), "Should not be in lost state after a single tile in upper corner");

        int afterMoveScore = game.getScore();

        assertEquals(initialScore, afterMoveScore, "Unexpected change in score on a no-op");

    }

    @Test
    public void testWinDetection() {
        int[][] initialWinningBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(initialWinningBoard, false);

        assertTrue(game.isWon());
        assertFalse(game.isLost());
        assertFalse(game.move(Main.Direction.UP));    // Ensure no-op does affect win state
    }

    private boolean compareBoards(int[][] board, int[][] otherBoard) {
        for (int row = 0; row < 4; ++row) {
            for (int col = 0; col < 4; ++col) {
                if (board[row][col] != otherBoard[row][col]) {
                    return false;
                }
            }
        }
        return true;
    }
}