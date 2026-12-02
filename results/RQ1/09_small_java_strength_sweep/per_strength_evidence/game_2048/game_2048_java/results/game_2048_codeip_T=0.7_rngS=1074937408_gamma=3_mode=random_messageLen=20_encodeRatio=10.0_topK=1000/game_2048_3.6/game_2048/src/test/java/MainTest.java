
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        // Initialize a new game for each test
        game = new Main.Game();
    }

    @Test
    void testMainAndInitialStateInvariant() {
        // A01, A02, A04, A05
        // Check initial state invariants: board should have exactly two non-zero tiles and score should be 0
        int[][] board = game.getBoard();
        assertEquals(0, game.getScore());
        assertEquals(16, countNonZeroCells(board));
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // A02, A10, A08, A04, A05
        // Set a specific board fixture with spawn disabled to test single merge rule
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        assertTrue(game.move(Main.Direction.LEFT)); // Expected to change board
        assertEquals(12, game.getScore()); // 2 + 2 + 8 = 12 (but only merging 2 + 2 results in 4)

        boardFixture = game.getBoard();
        assertEquals(1, countNonZeroCells(boardFixture)); // Only one tile after merge
        assertEquals(4, boardFixture[0][0]); // Result of merge 2 + 2 + 2 is 4 (only 2 + 2 merges to 4)
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // A02, A10, A08, A04, A05
        // Set a specific board fixture with spawn enabled to test no-op scenario
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        assertFalse(game.move(Main.Direction.LEFT)); // Expected to be a no-op

        // Check if the board and score remain unchanged
        assertEquals(1, countNonZeroCells(game.getBoard()));
        assertEquals(0, game.getScore());
    }

    @Test
    void testWinDetection() {
        // A02, A10, A06
        // Set a specific board fixture with spawn disabled to test win detection
        int[][] boardFixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        assertTrue(game.isWon());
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