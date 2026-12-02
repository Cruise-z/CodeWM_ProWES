import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        Main main = new Main();
        Main.Game game = new Main.Game();

        int[][] board = game.getBoard();
        int score = game.getScore();

        // Assert that the score is 0
        assertEquals(0, score);

        // Assert that the board has exactly two non-zero tiles
        int nonZeroCount = 0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(2, nonZeroCount);
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        Main.Game game = new Main.Game();
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int expectedScore = 4;

        int[][] board = game.getBoard();
        int score = game.getScore();

        // Assert that the board matches the expected state
        assertArrayEquals(expectedBoard, board);

        // Assert that the score is incremented correctly
        assertEquals(expectedScore, score);
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        Main.Game game = new Main.Game();
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int expectedScore = 0;

        int[][] board = game.getBoard();
        int score = game.getScore();

        // Assert that the board remains unchanged
        assertArrayEquals(expectedBoard, board);

        // Assert that the score remains unchanged
        assertEquals(expectedScore, score);

        // Assert that the move is a no-op
        assertFalse(moved);
    }

    @Test
    public void testWinDetection() {
        Main.Game game = new Main.Game();
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        boolean won = game.isWon();

        // Assert that the game is won
        assertTrue(won);
    }
}