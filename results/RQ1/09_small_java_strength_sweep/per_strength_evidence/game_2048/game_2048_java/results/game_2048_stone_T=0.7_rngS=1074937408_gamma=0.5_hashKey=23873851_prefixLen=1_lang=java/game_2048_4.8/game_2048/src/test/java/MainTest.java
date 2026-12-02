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

        int[][] boardAfterMove = game.getBoard();
        assertArrayEquals(
                new int[][]{
                        {4, 2, 0, 0},
                        {0, 0, 0, 0},
                        {0, 0, 0, 0},
                        {0, 0, 0, 0}
                },
                boardAfterMove,
                "Board should be [4, 2, 0, 0] after moving LEFT with spawn disabled."
        );
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging two 2s into 4");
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
        boolean boardChanged = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();

        assertFalse(boardChanged, "Move should be no-op when no tiles can be merged or shifted");
        assertArrayEquals(
                new int[][]{
                        {2, 0, 0, 0},
                        {0, 0, 0, 0},
                        {0, 0, 0, 0},
                        {0, 0, 0, 0}
                },
                boardAfterMove,
                "Board should remain unchanged after moving LEFT with spawn enabled but nothing to move."
        );
        assertEquals(0, game.getScore(), "Score should remain 0 after a no-op move");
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
        boolean won = game.isWon();

        assertTrue(won, "isWon() should return true with a 2048 tile in board");
    }
}