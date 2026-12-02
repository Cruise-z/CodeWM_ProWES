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

        // Check board is a 4x4 matrix and has exactly two non-zero tiles
        assertEquals(4, board.length, "Board should be 4x4");
        for (int i = 0; i < board.length; i++) {
            assertEquals(4, board[i].length, "Board should be 4x4");
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount, "Initial board should have exactly two non-zero tiles");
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

        // Check the move was successful and board is correct
        assertTrue(moveResult, "Move should be successful");
        int[] expectedFirstRow = {4, 2, 0, 0};
        assertArrayEquals(expectedFirstRow, boardAfterMove[0], "First row should be [4, 2, 0, 0] after moving left");

        // Check score increased correctly
        assertEquals(4, score, "Score should increase by 4");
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

        // Check the move was a no-op and board is unchanged
        assertFalse(moveResult, "Move should be a no-op");
        int[] expectedFirstRow = {2, 0, 0, 0};
        assertArrayEquals(expectedFirstRow, boardAfterMove[0], "First row should remain [2, 0, 0, 0] after moving left");

        // Check score remained unchanged
        assertEquals(0, score, "Score should remain 0");

        // Check no tile spawned (board should remain unchanged in all rows)
        int nonZeroTilesCount = 0;
        for (int i = 0; i < boardAfterMove.length; i++) {
            for (int j = 0; j < boardAfterMove[i].length; j++) {
                if (boardAfterMove[i][j] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(1, nonZeroTilesCount, "Board should remain with exactly one non-zero tile");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        int[][] fixture = {
                {1024, 1024, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(fixture, false);
        boolean winResult = game.isWon();

        // Check win state is true
        assertTrue(winResult, "Game should be won if a tile has reached 2048 or higher");

        // Additional check with a tile below 2048
        int[][] fixtureNoWin = {
                {1024, 256, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureNoWin, false);
        boolean winResultNoWin = game.isWon();

        // Check win state is false
        assertFalse(winResultNoWin, "Game should not be won if no tile has reached 2048 or higher");
    }
}