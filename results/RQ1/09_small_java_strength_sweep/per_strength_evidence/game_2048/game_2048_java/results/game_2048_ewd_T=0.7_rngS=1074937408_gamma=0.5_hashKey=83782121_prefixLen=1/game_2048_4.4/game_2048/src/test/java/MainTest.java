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
        Main.Game testGame = new Main.Game();
        int[][] board = testGame.getBoard();
        assertEquals(2, countNonZeroTiles(board), "Board should have exactly two non-zero tiles");
        assertEquals(0, testGame.getScore(), "Initial score should be zero");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false); // Disable spawn for testing
        assertTrue(game.move(Main.Direction.LEFT), "Moving left should change the board");
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state should match after one merge per tile");
        assertEquals(4, game.getScore(), "Score should increase by 4 due to one merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true); // Spawn is enabled, should not affect no-op move
        assertFalse(game.move(Main.Direction.LEFT), "Moving left should not change the board");
        assertArrayEquals(boardFixture, game.getBoard(), "Board state should remain the same");
        assertEquals(0, game.getScore(), "Score should remain zero");
    }

    @Test
    public void testWinDetection() {
        int[][] boardFixture = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        };
        game.setBoardFixture(boardFixture, false); // Disable spawn for testing
        assertTrue(game.isWon(), "Game should be won with a 2048 tile");
    }

    private int countNonZeroTiles(int[][] board) {
        int nonZeroCount = 0;
        for (int i = 0; i < board.length; ++i) {
            for (int j = 0; j < board[i].length; ++j) {
                if (board[i][j] > 0) {
                    nonZeroCount++;
                }
            }
        }
        return nonZeroCount;
    }
}