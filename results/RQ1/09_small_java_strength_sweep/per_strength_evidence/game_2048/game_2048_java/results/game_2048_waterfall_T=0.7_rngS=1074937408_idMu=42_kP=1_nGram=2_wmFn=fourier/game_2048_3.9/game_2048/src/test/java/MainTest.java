import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        // This test ensures that creating a new Game object initializes the board with exactly two non-zero tiles
        // and the score is 0.
        Main.Game game = new Main.Game();
        int[][] board = game.getBoard();
        int score = game.getScore();
        assertEquals(0, score, "Score should be 0 after initialization");
        assertEquals(2, countNonZeroTiles(board), "Exactly two non-zero tiles should be present on the board");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // This test ensures that a single move in a specific direction results in a single merge and the correct score increment.
        // Disable post-move spawning to isolate the test.
        Main.Game game = new Main.Game();
        int[][] initialBoard = new int[][] {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);
        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = new int[][] {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertTrue(moveResult, "Move should return true as the board changed");
        assertEquals(4, game.getScore(), "Score should increase by 4 after the move");
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state should match expected state after the move");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // This test ensures that a move that doesn't change the board does not spawn a new tile and the score remains unchanged.
        // Enable post-move spawning to check that no tile is spawned on a no-op move.
        Main.Game game = new Main.Game();
        int[][] initialBoard = new int[][] {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, true);
        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = new int[][] {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertFalse(moveResult, "Move should return false as the board did not change");
        assertEquals(0, game.getScore(), "Score should remain 0 after the no-op move");
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state should remain unchanged after the no-op move");
    }

    @Test
    public void testWinDetection() {
        // This test ensures that the win condition is correctly detected when a 2048 tile is present on the board.
        // Disable post-move spawning to isolate the test.
        Main.Game game = new Main.Game();
        int[][] winningBoard = new int[][] {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(winningBoard, false);
        assertTrue(game.isWon(), "isWon should return true as a 2048 tile is present on the board");
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    count++;
                }
            }
        }
        return count;
    }
}