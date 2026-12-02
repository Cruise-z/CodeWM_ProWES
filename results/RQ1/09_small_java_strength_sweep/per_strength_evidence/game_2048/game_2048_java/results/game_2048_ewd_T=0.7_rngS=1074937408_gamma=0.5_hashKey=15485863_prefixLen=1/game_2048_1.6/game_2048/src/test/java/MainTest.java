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

        assertEquals(0, score, "Initial score should be 0");
        assertEquals(countNonZeroTiles(board), 2, "Initial board should have exactly two non-zero tiles");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should return true");

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        int score = game.getScore();

        assertArrayEquals(expectedBoard, actualBoard, "Board state after move LEFT is incorrect");
        assertEquals(4, score, "Score should increase by 4 after merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should return false");

        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        int score = game.getScore();

        assertArrayEquals(expectedBoard, actualBoard, "Board state after no-op move LEFT should remain unchanged");
        assertEquals(0, score, "Score should remain unchanged after no-op move");
    }

    @Test
    public void testWinDetection() {
        int[][] fixtureBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        assertTrue(game.isWon(), "Game should be won with a 2048 tile");
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] != 0) {
                    count++;
                }
            }
        }
        return count;
    }

    private void assertArrayEquals(int[][] expected, int[][] actual, String message) {
        assertEquals(expected.length, actual.length, message + ": Number of rows mismatch");
        for (int r = 0; r < expected.length; r++) {
            assertArrayEquals(expected[r], actual[r], message + ": Row " + r + " mismatch");
        }
    }
}