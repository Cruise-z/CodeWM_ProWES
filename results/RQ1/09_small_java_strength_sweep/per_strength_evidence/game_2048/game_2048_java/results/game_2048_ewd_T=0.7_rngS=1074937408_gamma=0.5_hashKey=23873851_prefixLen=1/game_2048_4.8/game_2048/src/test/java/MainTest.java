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
        // A01 = public static void main(String[] args)
        // A02 = public Game()
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;
        int score = game.getScore();

        // Check score
        assertEquals(0, score, "Initial score should be zero");

        // Check board dimensions
        assertEquals(4, board.length, "Board should be 4x4");
        for (int[] row : board) {
            assertEquals(4, row.length, "Board should be 4x4");
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        // Check number of non-zero tiles
        assertEquals(2, nonZeroTilesCount, "Initial board should contain exactly two non-zero tiles");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        int[][] board = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(board, false);

        boolean moveResult = game.move(Main.Game.Direction.LEFT);
        int[][] updatedBoard = game.getBoard();
        int score = game.getScore();

        // Check board after moving left
        int[] expectedFirstRow = {4, 2, 0, 0};
        int[] actualFirstRow = updatedBoard[0];
        assertArrayEquals(expectedFirstRow, actualFirstRow, "First row should be merged to {4, 2, 0, 0}");
        // Check score after moving left
        assertEquals(4, score, "Score should increase by the merged tile value (4)");

        // Check board after moving left again (no change expected)
        moveResult = game.move(Main.Game.Direction.LEFT);
        int[] unchangedFirstRow = {4, 2, 0, 0};
        actualFirstRow = game.getBoard()[0];
        score = game.getScore();
        assertArrayEquals(unchangedFirstRow, actualFirstRow, "First row should remain {4, 2, 0, 0}");
        // Score should remain unchanged
        assertEquals(4, score, "Score should remain 4");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        int[][] board = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(board, true);

        boolean moveResult = game.move(Main.Game.Direction.LEFT);
        int[][] updatedBoard = game.getBoard();
        int score = game.getScore();
        int nonZeroTilesCount = countNonZeroTiles(updatedBoard);

        // Check board after moving left (no change expected)
        int[] expectedFirstRow = {2, 0, 0, 0};
        int[] actualFirstRow = updatedBoard[0];
        assertArrayEquals(expectedFirstRow, actualFirstRow, "First row should remain {2, 0, 0, 0}");
        // Check score after moving left
        assertEquals(0, score, "Score should remain zero as there was no merge");

        // Check number of non-zero tiles
        assertEquals(1, nonZeroTilesCount, "No additional tiles should be spawned on a no-op");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        int[][] board = {
                {1024, 256, 64, 32},
                {16, 32, 64, 256},
                {1024, 256, 64, 32},
                {16, 32, 64, 2048} // Contains a tile of 2048
        };

        game.setBoardFixture(board, false);

        boolean wonResult = game.isWon();

        // Check win state
        assertTrue(wonResult, "isWon() should return true if a tile of at least 2048 is present on the board");
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    count++;
                }
            }
        }
        return count;
    }
}