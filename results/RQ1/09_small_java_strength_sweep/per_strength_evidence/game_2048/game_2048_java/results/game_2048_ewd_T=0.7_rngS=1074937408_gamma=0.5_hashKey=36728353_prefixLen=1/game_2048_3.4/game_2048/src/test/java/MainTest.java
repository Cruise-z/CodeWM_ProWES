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
        for (int i = 0; i < Main.Game.BOARD_SIZE; i++) {
            for (int j = 0; j < Main.Game.BOARD_SIZE; j++) {
                if (board[i][j] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "Initial state should have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] initialBoard = new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(initialBoard, false);

        boolean boardChanged = game.move(Main.Direction.LEFT);

        int[][] expectedBoard = new int[][]{
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        int score = game.getScore();

        assertTrue(boardChanged, "Move left should change the board.");
        assertArrayEquals(expectedBoard[0], game.getBoard()[0], "Row should be merged correctly.");
        assertArrayEquals(expectedBoard[1], game.getBoard()[1], "Other rows should remain unchanged.");
        assertArrayEquals(expectedBoard[2], game.getBoard()[2], "Other rows should remain unchanged.");
        assertArrayEquals(expectedBoard[3], game.getBoard()[3], "Other rows should remain unchanged.");
        assertEquals(4, score, "Score should increase by 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] initialBoard = new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(initialBoard, true);

        boolean boardChanged = game.move(Main.Direction.LEFT);

        int[][] expectedBoard = new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        int score = game.getScore();

        assertFalse(boardChanged, "Move left should be a no-op.");
        assertArrayEquals(expectedBoard[0], game.getBoard()[0], "Board should remain unchanged.");
        assertArrayEquals(expectedBoard[1], game.getBoard()[1], "Board should remain unchanged.");
        assertArrayEquals(expectedBoard[2], game.getBoard()[2], "Board should remain unchanged.");
        assertArrayEquals(expectedBoard[3], game.getBoard()[3], "Board should remain unchanged.");
        assertEquals(0, score, "Score should remain unchanged.");
    }

    @Test
    public void testWinDetection() {
        int[][] initialBoard = new int[][]{
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(initialBoard, false);

        boolean isWon = game.isWon();

        assertTrue(isWon, "Should detect win with a tile value of 2048.");
    }
}