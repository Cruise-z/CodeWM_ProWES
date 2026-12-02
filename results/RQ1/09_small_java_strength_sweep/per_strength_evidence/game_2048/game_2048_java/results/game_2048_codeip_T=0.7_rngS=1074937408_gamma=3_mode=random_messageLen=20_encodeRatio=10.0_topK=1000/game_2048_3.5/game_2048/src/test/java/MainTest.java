
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        // Initialize a new game for each test
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // A01, A02, A04, A05
        // Create a Game and verify that:
        // 1. The board has exactly two non-zero tiles
        // 2. The score is 0

        // Get the initial board and score
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Verify that score is 0
        assertEquals(0, score, "Initial score should be 0");

        // Verify that exactly two non-zero tiles are present on the board
        int nonZeroCount = countNonZeroCells(board);
        assertEquals(2, nonZeroCount, "Exactly two non-zero tiles should be on the initial board");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02, A10, A08, A04, A05
        // Create a Game and set a specific board fixture, then move LEFT:
        // 1. Ensure that only a single merge happens per tile per move
        // 2. Ensure that the score is updated correctly

        // Create and set a specific board fixture with spawn disabled
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Perform the LEFT move
        assertTrue(game.move(Main.Direction.LEFT), "Left move should change the board");

        // Get the new board and score
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Verify that the row after the move is [4, 2, 0, 0]
        assertTrue(Arrays.deepEquals(new int[][]{
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}}, board), "Board state after LEFT move is incorrect");

        // Verify that the score increased by 4 (due to merging 2 + 2 into 4)
        assertEquals(4, score, "Score after LEFT move should be 4");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02, A10, A08, A04, A05
        // Create a Game and set a specific board fixture, then move LEFT:
        // 1. Ensure that no change happens on the board
        // 2. Ensure that no spawn occurs

        // Create and set a specific board fixture with spawn enabled
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        // Attempt to perform the LEFT move
        assertFalse(game.move(Main.Direction.LEFT), "Left move should NOT change the board for the no-op scenario");

        // Get the new board and score
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Verify that no change occurred on the board
        assertTrue(Arrays.deepEquals(new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}}, board), "Board state after LEFT move in no-op scenario is incorrect");

        // Verify that no spawn occurred (score should remain 0 since no merge happened)
        assertEquals(0, score, "Score after LEFT move in no-op scenario should remain 0");
    }

    @Test
    public void testWinDetection() {
        // A02, A10, A06
        // Create a Game and set a specific board fixture with spawn disabled:
        // 1. Ensure that if the game has a 2048 tile, isWon() should return true

        // Create and set a specific board fixture with spawn disabled containing a 2048 tile
        int[][] boardFixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Check if the game is won (which should be true due to the 2048 tile present)
        assertTrue(game.isWon(), "isWon() should return true when a 2048 tile is present");
    }

    private int countNonZeroCells(int[][] board) {
        // Helper function to count non-zero cells in the board
        int count = 0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] != 0) {
                    count++;
                }
            }
        }
        return count;
    }
}