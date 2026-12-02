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

        assertEquals(2, nonZeroTilesCount, "Initial state must have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score must be 0.");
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

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertTrue(moved, "Move should change the board.");
        assertEquals(4, scoreAfterMove, "Score should increase by 4.");

        int[] firstRowAfterMove = boardAfterMove[0];
        assertArrayEquals(new int[]{4, 2, 0, 0}, firstRowAfterMove, "First row should be [4, 2, 0, 0].");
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

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertFalse(moved, "Move should be a no-op.");
        assertEquals(0, scoreAfterMove, "Score should remain unchanged at 0.");
        
        int[] firstRowAfterMove = boardAfterMove[0];
        assertArrayEquals(new int[]{2, 0, 0, 0}, firstRowAfterMove, "First row should remain [2, 0, 0, 0].");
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

        assertTrue(isWon, "Win condition must be met when a tile is at least 2048.");
    }
}