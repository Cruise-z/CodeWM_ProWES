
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
        // Verify that after creating a Game, board has exactly two non-zero tiles and score is 0
        int[][] board = game.getBoard();
        assertEquals(0, game.getScore());
        assertEquals(2, countNonZeroTiles(board));
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // Use fixture row [2,2,2,0] and spawn disabled, move LEFT
        // Expected row after move: [4,2,0,0], score increase: +4
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        assertTrue(game.move(Main.Direction.LEFT));

        // Verify expected state and score
        int[][] expectedBoardAfterMove = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertEquals(expectedBoardStateToString(expectedBoardAfterMove), boardStateToString(game.getBoard()));
        assertEquals(4, game.getScore());
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // Use fixture row [2,0,0,0] and spawn enabled, move LEFT
        // Expected row after move: [2,0,0,0], score unchanged: +0, no spawn
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        assertFalse(game.move(Main.Direction.LEFT));

        // Verify expected state and score
        assertEquals(boardStateToString(boardFixture), boardStateToString(game.getBoard()));
        assertEquals(0, game.getScore());
    }

    @Test
    void testWinDetection() {
        // Use a board containing a 2048 tile and spawn disabled, verify isWon() returns true
        int[][] boardFixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        assertTrue(game.isWon());
    }

    // Helper function to count non-zero tiles in the board
    private static int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] > 0) {
                    count++;
                }
            }
        }
        return count;
    }

    // Helper function to convert board state to string for easy comparison in tests
    private static String boardStateToString(int[][] board) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                sb.append(board[i][j]).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString().trim();
    }

    // Helper function to compare expected board state to the actual state in string format
    private static String expectedBoardStateToString(int[][] board) {
        return boardStateToString(board);
    }
}