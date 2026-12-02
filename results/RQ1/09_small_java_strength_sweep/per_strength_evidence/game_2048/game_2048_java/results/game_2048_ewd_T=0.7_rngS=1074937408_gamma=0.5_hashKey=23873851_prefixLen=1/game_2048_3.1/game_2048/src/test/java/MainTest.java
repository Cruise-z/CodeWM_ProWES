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
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "Board should have exactly two non-zero tiles");
        assertEquals(0, game.getScore(), "Initial score should be zero");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        int[][] fixture = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(fixture, false);
        boolean moved = game.move(Main.Direction.LEFT);

        int[][] boardAfterMove = game.getBoard();

        int[] expectedFirstRow = {4, 2, 0, 0};
        int[] actualFirstRow = boardAfterMove[0];

        assertTrue(moved, "Move should be successful and return true");
        assertArrayEquals(expectedFirstRow, actualFirstRow, "First row should be merged to [4, 2, 0, 0]");
        assertEquals(4, game.getScore(), "Score should increase by 4 after the move");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        int[][] fixture = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(fixture, true);
        boolean moved = game.move(Main.Direction.LEFT);

        int[][] boardAfterMove = game.getBoard();

        int[] expectedFirstRow = {2, 0, 0, 0};
        int[] actualFirstRow = boardAfterMove[0];

        assertFalse(moved, "Move should be no-op and return false");
        assertArrayEquals(expectedFirstRow, actualFirstRow, "First row should remain [2, 0, 0, 0]");
        assertEquals(0, game.getScore(), "Score should remain zero");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        int[][] fixture = {
                {1024, 256, 64, 32},
                {8, 4, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 2048} // 2048 tile in the last cell
        };

        game.setBoardFixture(fixture, false);
        boolean won = game.isWon();

        assertTrue(won, "isWon() should return true if a tile reaches 2048");
    }
}