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
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board[i][j] != 0) {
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
        game.setBoardFixture(new int[][] {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int score = game.getScore();

        // Assert that the move changed the board
        assertTrue(moved);

        // Assert that the score increased by 4
        assertEquals(4, score);

        // Assert that the first row is [4, 2, 0, 0]
        assertArrayEquals(new int[]{4, 2, 0, 0}, boardAfterMove[0]);

        // Assert that no additional spawn occurred
        int nonZeroCount = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (boardAfterMove[i][j] != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(2, nonZeroCount);
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        Main main = new Main();
        Main.Game game = main.new Game();
        game.setBoardFixture(new int[][] {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, true);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int score = game.getScore();

        // Assert that the move did not change the board
        assertFalse(moved);

        // Assert that the score did not increase
        assertEquals(0, score);

        // Assert that no tile spawned on a no-op
        int nonZeroCount = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (boardAfterMove[i][j] != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(1, nonZeroCount);
    }

    @Test
    public void testWinDetection() {
        Main main = new Main();
        Main.Game game = main.new Game();
        game.setBoardFixture(new int[][] {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        boolean won = game.isWon();

        // Assert that the game is won deterministically
        assertTrue(won);
    }
}