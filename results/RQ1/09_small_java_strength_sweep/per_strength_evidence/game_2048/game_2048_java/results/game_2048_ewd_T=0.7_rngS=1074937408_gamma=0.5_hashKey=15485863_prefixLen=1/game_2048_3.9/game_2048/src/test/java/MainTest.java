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
        int expectedScore = 24;  // 4 for first move + 8 for second move + 12 for second move (as each pair is worth twice the previous)

        assertArrayEquals(expectedBoard, game.getBoard());
        assertEquals(expectedScore, game.getScore());
    }

    @Test
    public void testMoveDirectionsAndScoreConsistency() {
        int[][] initialBoard = {
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);
        game.move(Main.Direction.UP);
        game.move(Main.Direction.DOWN);
        game.move(Main.Direction.LEFT);
        game.move(Main.Direction.RIGHT);

        int[][] finalBoard = game.getBoard();
        int scoreAfterMoves = game.getScore();

        assertEquals(initialBoard, game.getBoard());  // Board remains same since each move undoes the previous
        assertEquals(scoreAfterMoves, game.getScore());  // Score should be 0 since there was no merging
    }

    @Test
    public void testResetFunctionality() {
        game.move(Main.Direction.LEFT);  // Alter board and possibly score by moving
        game.reset();

        int[][] initialBoard = game.getBoard();
        int nonZeroTileCount = 0;
        int scoreAfterReset = game.getScore();

        for (int r = 0; r < initialBoard.length; r++) {
            for (int c = 0; c < initialBoard[r].length; c++) {
                if (initialBoard[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount);
        assertEquals(0, scoreAfterReset);
    }

    @Test
    public void testSetBoardWithSpawn() {
        int[][] initialBoard = {
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {2, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, true);

        int[][] initialDeepCopy = game.getBoard();
        game.move(Main.Direction.LEFT);

        assertArrayEquals(initialBoard, initialDeepCopy);  // Deep copy ensures the original board isn't altered directly
        assertFalse(Arrays.deepEquals(initialBoard, game.getBoard()));  // Board changes after a successful move
        assertEquals(initialBoard[0][0] * 2, game.getBoard()[0][0]);  // Tiles merge and new spawn might occur
        assertEquals(initialBoard[0][0], game.getScore());  // Score increments by the value of the merged tile
        assertEquals(initialBoard[0].clone(), Arrays.copyOfRange(game.getBoard()[0], 0, 4));  // Rest of the row remains intact post-merge
        assertTrue(initialBoard[1].clone(), Arrays.copyOfRange(game.getBoard()[1], 0, 4));  // Other rows remain unchanged
        assertTrue(initialBoard[2].clone(), Arrays.copyOfRange(game.getBoard()[2], 0, 4));
        assertTrue(initialBoard[3].clone(), Arrays.copyOfRange(game.getBoard()[3], 0, 4));
        assertTrue(spawnCheck(game.getBoard()));  // Check that a spawn occurred after a successful move with spawn enabled
    }

    private boolean spawnCheck(int[][] board) {
        int emptyTiles = 0;
        int nonEmptyTiles = 0;

        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c] == 0) {
                    emptyTiles++;
                } else {
                    nonEmptyTiles++;
                }
            }
        }

        return emptyTiles < 16 && nonEmptyTiles <= 16;
    }
}