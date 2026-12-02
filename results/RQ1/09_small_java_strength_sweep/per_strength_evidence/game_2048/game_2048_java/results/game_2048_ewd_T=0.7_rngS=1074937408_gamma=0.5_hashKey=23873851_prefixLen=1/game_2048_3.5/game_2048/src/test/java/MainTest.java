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

        // Check score is initialized to 0
        assertEquals(0, score, "Initial score should be 0");

        // Check board is initialized with exactly two non-zero tiles
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "Initial board should contain exactly two non-zero tiles");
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
        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int score = game.getScore();

        // Check board after moving left
        int[] expectedFirstRow = {4, 2, 0, 0};
        assertArrayEquals(expectedFirstRow, boardAfterMove[0], "Row after moving left should be [4, 2, 0, 0]");
        
        // Check score after moving left
        assertEquals(4, score, "Score after moving left should increase by 4");
        
        // Check only one tile merges in a move
        int nonZeroTilesCount = 0;
        for (int[] row : boardAfterMove) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "Only two tiles should remain after merging once");

        // Check no additional spawn
        moveResult = game.move(Main.Direction.LEFT);
        boardAfterMove = game.getBoard();
        score = game.getScore();
        expectedFirstRow = {6, 2, 0, 0};
        assertArrayEquals(expectedFirstRow, boardAfterMove[0], "No additional spawn should occur after second move left");

        // Check score after second move left
        assertEquals(4, score, "Score should remain 4 after second move left which is a no-op");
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
        int[][] boardAfterMove = game.getBoard();
        int score = game.getScore();

        // Check board after moving left
        int[] expectedFirstRow = {2, 0, 0, 0};
        assertArrayEquals(expectedFirstRow, boardAfterMove[0], "No-op move should leave board unchanged");

        // Check score after moving left
        assertEquals(0, score, "No-op move should leave score unchanged");

        // Check no tile spawns on a no-op
        int nonZeroTilesCount = 0;
        for (int[] row : boardAfterMove) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(1, nonZeroTilesCount, "No-op move should result in no additional tiles");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        int[][] fixture = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(fixture, false);
        boolean winState = game.isWon();

        // Check win state
        assertTrue(winState, "Board with a tile value of 2048 should be in a win state");
    }
}