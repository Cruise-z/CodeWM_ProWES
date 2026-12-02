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
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "Initial board should have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] board = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(board, false);

        boolean moved = game.move(Main.Direction.LEFT);

        assertTrue(moved, "Move left should have been successful.");

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Incorrect board state after moving left.");

        int score = game.getScore();
        assertEquals(4, score, "Score should have increased by 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] board = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(board, true);

        boolean moved = game.move(Main.Direction.LEFT);

        assertFalse(moved, "Move left should have been a no-op.");

        assertArrayEquals(board, game.getBoard(), "Board should remain unchanged after a no-op move.");

        int score = game.getScore();
        assertEquals(0, score, "Score should remain unchanged (0) after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        int[][] board = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(board, false);

        boolean isWon = game.isWon();

        assertTrue(isWon, "Win condition not met when a tile is 2048.");
    }
}