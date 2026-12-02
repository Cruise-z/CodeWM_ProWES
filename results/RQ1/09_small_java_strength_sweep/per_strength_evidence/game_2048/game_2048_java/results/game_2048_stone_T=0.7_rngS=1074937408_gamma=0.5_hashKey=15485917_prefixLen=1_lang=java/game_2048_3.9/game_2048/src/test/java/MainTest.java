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
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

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

        assertArrayEquals(expectedBoard, board);
        assertEquals(expectedScore, score);
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        Main.Game game = new Main.Game();
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int expectedScore = 0;

        assertFalse(moved);
        assertArrayEquals(expectedBoard, game.getBoard());
        assertEquals(expectedScore, game.getScore());
    }

    @Test
    public void testWinDetection() {
        Main.Game game = new Main.Game();
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        boolean won = game.isWon();

        assertTrue(won);
    }
}