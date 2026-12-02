
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // A01 = public static void main(String[] args)
        // A02 = public Game()
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        Main.main(new String[]{});
        assertNotNull(game);
        int[][] board = game.getBoard();
        assertNotNull(board);
        assertEquals(2, countNonZeroTiles(board)); // Exactly two non-zero tiles
        assertEquals(0, game.getScore()); // Score is 0
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        int[][] boardState = new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(boardState, false); // No post-move spawns
        assertTrue(game.move(Main.Direction.LEFT));

        boardState = new int[][]{
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        checkBoardAndScore(boardState, game, 4); // Score should have increased by 4
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        int[][] boardState = new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(boardState, true); // Enable post-move spawns
        assertFalse(game.move(Main.Direction.LEFT));

        // Check that the board state is unchanged
        checkBoardAndScore(boardState, game, 0); // No changes, so score should remain 0
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        int[][] boardState = new int[][]{
            {1024, 512, 256, 128},
            {64, 32, 16, 8},
            {4, 2, 2048, 4},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(boardState, false); // No post-move spawns
        assertTrue(game.isWon());
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c] != 0) {
                    count++;
                }
            }
        }
        return count;
    }

    private void checkBoardAndScore(int[][] boardState, Main.Game game, int expectedScoreIncrement) {
        int[][] board = game.getBoard();
        assertNotNull(board);
        for (int r = 0; r < boardState.length; r++) {
            for (int c = 0; c < boardState[r].length; c++) {
                assertEquals(boardState[r][c], board[r][c]);
            }
        }
        assertEquals(expectedScoreIncrement, game.getScore(), "Expected score increment failed.");
    }
}