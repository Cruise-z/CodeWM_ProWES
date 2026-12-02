import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        Main main = new Main();
        Main.Game game = main.new Game();
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Assert that the score is 0
        assertEquals(0, score);

        // Assert that the board has exactly two non-zero tiles
        int nonZeroCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(2, nonZeroCount);
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        Main main = new Main();
        Main.Game game = main.new Game();
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int expectedScore = 4;
        int score = game.getScore();

        assertTrue(moved);
        assertEquals(expectedScore, score);

        for (int r = 0; r < 4; r++) {
            assertArrayEquals(expectedBoard[r], game.getBoard()[r]);
        }
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        Main main = new Main();
        Main.Game game = main.new Game();
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        boolean moved = game.move(Main.Direction.LEFT);
        int expectedScore = 0;
        int score = game.getScore();

        assertFalse(moved);
        assertEquals(expectedScore, score);

        for (int r = 0; r < 4; r++) {
            assertArrayEquals(fixture[r], game.getBoard()[r]);
        }
    }

    @Test
    public void testWinDetection() {
        Main main = new Main();
        Main.Game game = main.new Game();
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        boolean won = game.isWon();
        assertTrue(won);
    }
}