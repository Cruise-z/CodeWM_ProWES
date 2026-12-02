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

        int nonZeroTileCount = 0;
        for (int row = 0; row < 4; ++row) {
            for (int col = 0; col < 4; ++col) {
                if (board[row][col] != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "Initial state must have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score must be zero.");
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

        assertTrue(game.move(Main.Direction.LEFT), "Move left must change the board with the provided initial board and spawn disabled.");

        int[][] afterMove = game.getBoard();
        int score = game.getScore();

        int[] firstRow = afterMove[0];
        int sumFirstRow = 0;
        for (int num : firstRow) {
            sumFirstRow += num;
        }

        assertEquals(4, firstRow[0], "First tile in first row should be 4.");
        assertEquals(2, firstRow[1], "Second tile in first row should be 2.");
        assertEquals(0, firstRow[2], "Third tile in first row should be 0.");
        assertEquals(0, firstRow[3], "Fourth tile in first row should be 0.");
        assertEquals(4, score, "Score should be 4.");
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

        assertFalse(game.move(Main.Direction.LEFT), "Move left must not change board with the provided initial board and spawn disabled.");

        int[][] afterMove = game.getBoard();
        int score = game.getScore();

        int[] firstRow = afterMove[0];
        int sumFirstRow = 0;
        for (int num : firstRow) {
            sumFirstRow += num;
        }

        assertEquals(2, firstRow[0], "First tile in first row should remain 2.");
        assertEquals(0, firstRow[1], "Second tile in first row should remain 0.");
        assertEquals(0, firstRow[2], "Third tile in first row should remain 0.");
        assertEquals(0, firstRow[3], "Fourth tile in first row should remain 0.");
        assertEquals(0, score, "Score should remain 0.");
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

        assertTrue(game.isWon(), "With a board containing a 2048 tile and spawn disabled, isWon should return true.");
    }
}