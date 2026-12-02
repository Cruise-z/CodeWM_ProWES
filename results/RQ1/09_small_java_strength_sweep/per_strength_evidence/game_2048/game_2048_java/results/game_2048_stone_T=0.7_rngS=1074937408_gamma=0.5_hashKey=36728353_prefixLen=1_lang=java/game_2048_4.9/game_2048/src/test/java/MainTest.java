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

        int numberOfNonZeroTiles = 0;
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] != 0) {
                    numberOfNonZeroTiles++;
                }
            }
        }

        assertEquals(2, numberOfNonZeroTiles, "Initial board should have exactly two non-zero tiles.");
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

        boolean boardChanged = game.move(Main.Direction.LEFT);
        int newScore = game.getScore();

        assertTrue(boardChanged, "Move left should change the board when there are merge possibilities.");

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Move left did not result in correct board transformation after single merge.");
        assertEquals(4, newScore, "Score should increase by 4 due to merging two tiles of value 2 into one tile of value 4.");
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

        boolean boardChanged = game.move(Main.Direction.LEFT);
        int newScore = game.getScore();

        assertFalse(boardChanged, "Move left is no-op and should not change the board when there are no merge possibilities.");
        assertEquals(2, board[0][0], "Move left did not change any values in board when it should be a no-op.");
        assertEquals(0, newScore, "Move left is no-op and thus score should remain unchanged (0) when it should be a no-op.");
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

        assertTrue(game.isWon(), "With a board containing a 2048 tile, isWon should return true.");
    }
}