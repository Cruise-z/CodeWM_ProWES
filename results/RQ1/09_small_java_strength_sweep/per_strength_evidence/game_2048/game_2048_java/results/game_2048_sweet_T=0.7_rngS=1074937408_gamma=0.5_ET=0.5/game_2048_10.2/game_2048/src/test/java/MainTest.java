
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        Main.Game game = new Main.Game();
        int[][] board = game.getBoard();
        int zeroCount = 0;
        int nonZeroCount = 0;

        for (int[] row : board) {
            for (int cell : row) {
                if (cell == 0) {
                    zeroCount++;
                } else {
                    nonZeroCount++;
                }
            }
        }

        assertEquals(14, zeroCount, "Board should have exactly twelve zero cells initially.");
        assertEquals(2, nonZeroCount, "Board should have exactly two non-zero initially.");
        assertEquals(0, game.getScore(), "Initial score should be zero.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        Main.Game game = new Main.Game();
        // Use setBoardFixture to set a known board state for testing
        // Example board where a single move left results in a merge
        int[][] boardState = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false); // No spawn after move
        assertTrue(game.move(Main.Direction.LEFT));
        
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertEquals(game.getMatrixValue(expectedBoard, 0, 0), game.getMatrixValue(game.getBoard(), 0, 0));
        assertEquals(game.getMatrixValue(expectedBoard, 0, 1), game.getMatrixValue(game.getBoard(), 0, 1));
        assertEquals(game.getMatrixValue(expectedBoard, 0, 2), game.getMatrixValue(game.getBoard(), 0, 2));
        assertEquals(game.getMatrixValue(expectedBoard, 0, 3), game.getMatrixValue(game.getBoard(), 0, 3));

        assertEquals(4, game.getScore(), "Score should increase by 4 after the merge.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        Main.Game game = new Main.Game();
        // Use setBoardFixture to set a known board state for testing
        // Example board where a move left is a no-op
        int[][] boardState = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, true); // spawn enabled
        assertFalse(game.move(Main.Direction.LEFT));
        
        assertEquals(game.getMatrixValue(boardState, 0, 0), game.getMatrixValue(game.getBoard(), 0, 0));
        assertEquals(game.getMatrixValue(boardState, 0, 1), game.getMatrixValue(game.getBoard(), 0, 1));
        assertEquals(game.getMatrixValue(boardState, 0, 2), game.getMatrixValue(game.getBoard(), 0, 2));
        assertEquals(game.getMatrixValue(boardState, 0, 3), game.getMatrixValue(game.getBoard(), 0, 3));

        assertEquals(0, game.getScore(), "Score should remain zero after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        Main.Game game = new Main.Game();
        // Use setBoardFixture to set a known board state for testing
        // Example board where a 2048 tile exists
        int[][] boardState = {
            {1024, 256, 256, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false); // No spawn after move
        assertTrue(game.isWon());
    }

    /*
     * Helper method to retrieve matrix values for easier testing
     */
    private int getMatrixValue(int[][] matrix, int row, int col) {
        return matrix[row][col];
    }
}