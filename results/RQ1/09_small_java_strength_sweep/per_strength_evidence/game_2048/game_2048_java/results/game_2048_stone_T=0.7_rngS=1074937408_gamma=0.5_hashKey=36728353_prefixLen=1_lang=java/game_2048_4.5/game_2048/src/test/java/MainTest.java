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
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "Initial board should have exactly two non-zero tiles");
        assertEquals(0, score, "Initial score should be 0");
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

        assertTrue(game.move(Main.Direction.LEFT), "Move left should change the board");

        int[][] afterMoveBoard = game.getBoard();
        int score = game.getScore();

        assertArrayEquals(
                new int[][]{
                        {4, 2, 0, 0},
                        {0, 0, 0, 0},
                        {0, 0, 0, 0},
                        {0, 0, 0, 0}
                },
                afterMoveBoard,
                "Incorrect board state after moving left"
        );

        assertEquals(4, score, "Incorrect score after moving left");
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

        assertFalse(game.move(Main.Direction.LEFT), "Move left should be a no-op");

        int[][] afterMoveBoard = game.getBoard();
        int score = game.getScore();

        assertArrayEquals(
                new int[][]{
                        {2, 0, 0, 0},
                        {0, 0, 0, 0},
                        {0, 0, 0, 0},
                        {0, 0, 0, 0}
                },
                afterMoveBoard,
                "Incorrect board state after a no-op left move"
        );

        assertEquals(0, score, "Incorrect score after a no-op left move");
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

        assertTrue(game.isWon(), "Should detect the win condition with a 2048 tile on the board");

        int score = game.getScore();

        assertEquals(0, score, "Incorrect score should remain 0 as no moves were made");
    }
}