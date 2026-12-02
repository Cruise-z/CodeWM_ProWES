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
        assertEquals(0, testGame.getScore(), "Initial score should be zero");
        assertEquals(2, countNonZeroTiles(board), "Initial board should have exactly two non-zero tiles");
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
        assertTrue(game.move(Main.Direction.LEFT), "Move should return true as the board changed");
        assertEquals(4, game.getScore(), "Score should increase by 4 due to merge");
        board = game.getBoard();
        assertArrayEquals(new int[]{4, 2, 0, 0}, board[0], "First row should be [4, 2, 0, 0]");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[1], "Second row should remain unchanged");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[2], "Third row should remain unchanged");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[3], "Fourth row should remain unchanged");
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
        assertFalse(game.move(Main.Direction.LEFT), "Move should return false as the board did not change");
        assertEquals(0, game.getScore(), "Score should remain zero");
        board = game.getBoard();
        assertArrayEquals(new int[]{2, 0, 0, 0}, board[0], "First row should remain unchanged");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[1], "Second row should remain unchanged");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[2], "Third row should remain unchanged");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[3], "Fourth row should remain unchanged");
    }

    @Test
    public void testWinDetection() {
        int[][] board = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        };
        game.setBoardFixture(board, false);
        assertTrue(game.isWon(), "Game should be won with a 2048 tile");
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] != 0) {
                    count++;
                }
            }
        }
        return count;
    }
}