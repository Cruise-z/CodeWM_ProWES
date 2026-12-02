
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        game = new Main.Game();
    }

    @Test
    void testMainAndInitialStateInvariant() {
        // A01 = public static void main(String[] args)
        // A02 = public Game()
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()
        Main.main(new String[]{});
        assertNotNull(game);
        int[][] board = game.getBoard();
        assertEquals(2, countNonZeroTiles(board)); // Exactly two non-zero tiles
        assertEquals(0, game.getScore()); // Score is 0
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()
        int[][] boardFixture = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false); // Disable spawn
        assertTrue(game.move(Main.Direction.LEFT)); // Move LEFT
        int[][] boardAfterMove = game.getBoard();
        assertArrayEquals(new int[]{4, 2, 0, 0}, boardAfterMove[0]); // First row merged correctly
        assertEquals(4, game.getScore()); // Score increased by 4
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()
        int[][] boardFixture = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true); // Enable spawn
        assertFalse(game.move(Main.Direction.LEFT)); // Move LEFT is a no-op
        int[][] boardAfterMove = game.getBoard();
        assertArrayEquals(boardFixture, boardAfterMove); // Board unchanged
        assertEquals(0, game.getScore()); // Score unchanged
    }

    @Test
    void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()
        int[][] boardFixture = {
                {1024, 512, 256, 128},
                {64, 32, 16, 8},
                {4, 2, 2048, 2}, // 2048 tile present here
                {1, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false); // Disable spawn
        assertTrue(game.isWon()); // Should detect win with 2048 tile
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    count++;
                }
            }
        }
        return count;
    }
}