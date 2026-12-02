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

        assertEquals(2, nonZeroTilesCount, "Board should have exactly two non-zero tiles.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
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
        game.move(Main.Direction.LEFT);

        int[][] board = game.getBoard();
        assertEquals(4, board[0][0], "First tile in row should be 4 after merging.");
        assertEquals(2, board[0][1], "Second tile in row should be 2.");
        assertEquals(0, game.getScore(), "Score should increase only on merge, not on fixture setting.");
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
        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] board = game.getBoard();

        assertFalse(moveResult, "Move should be no-op and return false.");
        assertEquals(2, board[0][0], "Board should remain unchanged.");
        assertEquals(2, game.getScore(), "Score should remain unchanged on a no-op move.");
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
                {0, 0, 0, 2048}
        };

        game.setBoardFixture(fixture, false);
        boolean winResult = game.isWon();

        assertTrue(winResult, "A 2048 tile in board means the player has won.");
    }
}