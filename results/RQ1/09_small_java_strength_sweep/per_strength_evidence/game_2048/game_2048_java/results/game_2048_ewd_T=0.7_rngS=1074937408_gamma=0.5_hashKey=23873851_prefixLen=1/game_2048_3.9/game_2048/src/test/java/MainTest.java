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
        boolean moveResult = game.move(Main.Game.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int score = game.getScore();

        // Check board after moving left is correct
        int[][] expectedBoardAfterMove = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoardAfterMove, boardAfterMove, "Board should match expected state after moving left");

        // Check score increased correctly
        assertEquals(4, score, "Score should increase by the value of merged tiles");

        // Check board didn't change after non-changing move
        boolean anotherMoveResult = game.move(Main.Game.Direction.LEFT);
        int[][] boardAfterNonChangingMove = game.getBoard();
        int scoreAfterNonChangingMove = game.getScore();
        assertFalse(anotherMoveResult, "Move should be no-op");
        assertArrayEquals(boardAfterMove, boardAfterNonChangingMove, "Board should remain unchanged");
        assertEquals(score, scoreAfterNonChangingMove, "Score should remain unchanged");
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
        boolean moveResult = game.move(Main.Game.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int score = game.getScore();

        // Check board after moving left is unchanged
        int[][] expectedBoardAfterMove = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoardAfterMove, boardAfterMove, "Board should remain unchanged");

        // Check score remained unchanged
        assertEquals(0, score, "Score should remain unchanged");

        // Check board didn't change after non-changing move
        boolean anotherMoveResult = game.move(Main.Game.Direction.UP);
        int[][] boardAfterNonChangingMove = game.getBoard();
        int scoreAfterNonChangingMove = game.getScore();
        assertFalse(anotherMoveResult, "Move should be no-op");
        assertArrayEquals(boardAfterMove, boardAfterNonChangingMove, "Board should remain unchanged");
        assertEquals(score, scoreAfterNonChangingMove, "Score should remain unchanged");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        int[][] fixture = {
                {1024, 256, 64, 32},
                {8, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 2048} // 2048 tile in a non-trivial position to ensure detection works correctly
        };

        game.setBoardFixture(fixture, false);
        boolean won = game.isWon();

        // Check win detected correctly
        assertTrue(won, "A 2048 tile is present, game should be won");
    }
}