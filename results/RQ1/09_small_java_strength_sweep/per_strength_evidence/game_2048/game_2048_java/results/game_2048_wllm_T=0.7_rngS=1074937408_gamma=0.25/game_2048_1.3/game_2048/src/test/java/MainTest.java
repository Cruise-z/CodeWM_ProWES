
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

        // Main.main does not affect the test state directly, so we just initialize a Game
        assertNotNull(game);
        int[][] board = game.getBoard();
        assertEquals(4, board.length);
        for (int[] row : board) {
            assertEquals(4, row.length);
        }

        // Count non-zero tiles
        int nonZeroTiles = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTiles++;
                }
            }
        }
        assertEquals(2, nonZeroTiles);

        // Score should be 0 initially
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a fixture with a single row that can be merged
        int[][] boardFixture = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Move left, which should result in a single merge and score update
        assertTrue(game.move(Main.Direction.LEFT));

        // Verify the board state after the move
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify the score update
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a fixture with a single row that cannot be merged
        int[][] boardFixture = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        // Move left, which should be a no-op
        assertFalse(game.move(Main.Direction.LEFT));

        // Verify the board state remains unchanged
        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify the score remains unchanged
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set a fixture with a winning tile
        int[][] boardFixture = {
                {1024, 512, 256, 128},
                {64, 32, 16, 8},
                {4, 2, 1, 2048},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Check if the game is won
        assertTrue(game.isWon());
    }
}