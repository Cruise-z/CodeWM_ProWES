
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

        // Define the fixture board
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        // Disable spawn for the test
        boolean enablePostMoveSpawn = false;
        // Set the fixture board
        game.setBoardFixture(fixtureBoard, enablePostMoveSpawn);

        // Perform the LEFT move
        assertTrue(game.move(Main.Direction.LEFT), "A change should have occurred on the move LEFT");

        // Get the new board and score
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Expected state after LEFT move
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        // Verify that no additional spawn occurred
        assertEquals(expectedBoard[0][0], board[0][0], "Row [4,2,0,0]: First element should be 4");
        assertEquals(expectedBoard[0][1], board[0][1], "Row [4,2,0,0]: Second element should be 2");
        assertEquals(expectedBoard[0][2], board[0][2], "Row [4,2,0,0]: Third element should be 0");
        assertEquals(expectedBoard[0][3], board[0][3], "Row [4,2,0,0]: Fourth element should be 0");

        // Verify that score increased correctly
        assertEquals(4, score, "Score after merge should be 4");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02, A10, A08, A04, A05
        // Create a Game and set a specific board fixture, then move LEFT:
        // 1. Ensure that no change occurs on the move if no move is possible
        // 2. Ensure that no spawn happens on a no-op move

        // Define the fixture board
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        // Enable spawn for the test
        boolean enablePostMoveSpawn = true;
        // Set the fixture board
        game.setBoardFixture(fixtureBoard, enablePostMoveSpawn);

        // Perform the LEFT move
        assertFalse(game.move(Main.Direction.LEFT), "A change should NOT have occurred on the move LEFT");

        // Get the new board and score
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Expected state after LEFT move
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        // Verify that no change occurred
        assertTrue(Arrays.deepEquals(board, expectedBoard), "Board should remain unchanged after a no-op LEFT move");

        // Verify that score remains 0
        assertEquals(0, score, "Score should remain 0 after a no-op LEFT move");
    }

    @Test
    public void testWinDetection() {
        // A02, A10, A06
        // Create a Game and set a specific board fixture with a 2048 tile, then check if the game is won

        // Define the fixture board with a 2048 tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        // Disable spawn for the test
        boolean enablePostMoveSpawn = false;
        // Set the fixture board
        game.setBoardFixture(fixtureBoard, enablePostMoveSpawn);

        // Check if the game is won
        assertTrue(game.isWon(), "Game should report a win with a 2048 tile on the board");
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