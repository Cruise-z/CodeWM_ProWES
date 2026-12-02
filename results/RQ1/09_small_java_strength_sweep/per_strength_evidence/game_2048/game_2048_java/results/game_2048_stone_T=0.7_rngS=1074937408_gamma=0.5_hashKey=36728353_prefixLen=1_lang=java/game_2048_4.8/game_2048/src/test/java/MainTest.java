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

        assertArrayEquals(expectedBoard, game.getBoard(), "Move left did not result in the expected board state.");
        assertEquals(4, newScore, "Move left did not increase the score as expected.");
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

        assertFalse(boardChanged, "Move left should be a no-op when there are no merge possibilities.");
        assertEquals(0, newScore, "Move left did not keep the score unchanged as expected.");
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

        assertTrue(isWon, "Should report game is won as there is at least one tile >= 2048.");
    }
}