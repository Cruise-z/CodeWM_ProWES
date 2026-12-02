import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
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
        int nonZeroTileCount = 0;
        int score = game.getScore();

        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount);
        assertEquals(0, score);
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
        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int expectedScore = 4;

        assertArrayEquals(expectedBoard, game.getBoard());
        assertEquals(expectedScore, game.getScore());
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
        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int expectedScore = 0;

        assertArrayEquals(expectedBoard, game.getBoard());
        assertEquals(expectedScore, game.getScore());
    }

    @Test
    public void testWinDetection() {
        int[][] initialBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);

        assertTrue(game.isWon());
    }

    @Test
    public void testLossDetectionNoMoves() {
        int[][] initialBoard = {
                {2, 4, 2, 4},
                {4, 2, 4, 2},
                {2, 4, 2, 4},
                {4, 2, 4, 2}
        };
        game.setBoardFixture(initialBoard, false);

        assertTrue(game.isLost());
    }

    @Test
    public void testLossDetectionPossibleMove() {
        int[][] initialBoard = {
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);

        assertFalse(game.isLost());
    }

    @Test
    public void testScoreAfterMultipleMerges() {
        int[][] initialBoard = {
                {2, 2, 0, 0},
                {2, 2, 0, 0},
                {2, 2, 0, 0},
                {2, 2, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);
        game.move(Main.Direction.LEFT);
        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
                {8, 0, 0, 0},
                {8, 0, 0, 0},
                {8, 0, 0, 0},
                {8, 0, 0, 0}
        };
        int expectedScore = 24;  // 4 points from the first move (2+2), 8 * 2 points from the second (2+2+2+2)

        assertArrayEquals(expectedBoard, game.getBoard());
        assertEquals(expectedScore, game.getScore());
    }

    @Test
    public void testResetFunctionality() {
        game.setBoardFixture(new int[4][4], false);
        game.move(Main.Direction.UP);
        game.reset();

        int[][] initialBoard = game.getBoard();
        int nonZeroTileCount = 0;
        int score = game.getScore();

        for (int r = 0; r < initialBoard.length; r++) {
            for (int c = 0; c < initialBoard[r].length; c++) {
                if (initialBoard[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount);
        assertEquals(0, score);
    }
}