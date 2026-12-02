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
        for (int row = 0; row < Main.Game.BOARD_SIZE; row++) {
            for (int col = 0; col < Main.Game.BOARD_SIZE; col++) {
                if (board[row][col] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "Board should have exactly two non-zero tiles initially.");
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

        assertTrue(boardChanged, "Board should have changed.");
        assertArrayEquals(expectedBoard, game.getBoard(), "Incorrect board state after move.");
        assertEquals(4, score, "Score should have increased by 4.");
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

        assertFalse(boardChanged, "Board should remain unchanged.");
        assertArrayEquals(expectedBoard, game.getBoard(), "Incorrect board state after move.");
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

        assertTrue(game.isWon(), "Game should be won as there is a tile with value 2048.");
    }
}