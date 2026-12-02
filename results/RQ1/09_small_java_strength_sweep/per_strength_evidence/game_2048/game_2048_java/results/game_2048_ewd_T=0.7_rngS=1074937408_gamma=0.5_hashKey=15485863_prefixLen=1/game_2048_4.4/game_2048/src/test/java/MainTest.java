import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
        int[][] initialBoard = game.getBoard();
        int initialScore = game.getScore();
        Assertions.assertEquals(2, countNonZeroCells(initialBoard));
        Assertions.assertEquals(0, initialScore);
    }

    private int countNonZeroCells(int[][] board) {
        int count = 0;
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c] > 0) {
                    count++;
                }
            }
        }
        return count;
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        int[][] initialBoard = game.getBoard();
        int initialScore = game.getScore();
        Assertions.assertEquals(2, countNonZeroCells(initialBoard));
        Assertions.assertEquals(0, initialScore);
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        game.setBoardFixture(new int[][] {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);
        game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        int actualScore = game.getScore();
        Assertions.assertTrue(compareBoards(actualBoard, expectedBoard));
        Assertions.assertEquals(4, actualScore);
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        game.setBoardFixture(new int[][] {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, true);
        game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        int actualScore = game.getScore();
        Assertions.assertTrue(compareBoards(actualBoard, expectedBoard));
        Assertions.assertEquals(0, actualScore);
    }

    @Test
    public void testWinDetection() {
        game.setBoardFixture(new int[][] {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);
        Assertions.assertTrue(game.isWon());
    }

    private boolean compareBoards(int[][] actual, int[][] expected) {
        if (actual.length != expected.length) {
            return false;
        }
        for (int r = 0; r < actual.length; r++) {
            if (!Arrays.equals(actual[r], expected[r])) {
                return false;
            }
        }
        return true;
    }
}