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
        // Check that the initial board has exactly two non-zero tiles
        int nonZeroTiles = 0;
        int[][] board = game.getBoard();
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTiles++;
                }
            }
        }
        assertEquals(2, nonZeroTiles, "Initial board should have exactly two non-zero tiles");

        // Check that the initial score is 0
        assertEquals(0, game.getScore(), "Initial score should be 0");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Disable spawn for this test
        game.setBoardFixture(new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Move left and check the result
        assertTrue(game.move(Main.Direction.LEFT), "Board should have changed");

        // Expected board after move left
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        // Verify board after move
        int[][] board = game.getBoard();
        assertArrayEquals(expectedBoard, board, "Board state after move left should match expected state");

        // Verify score is updated correctly
        assertEquals(4, game.getScore(), "Score should be 4 after merging two 2s into a 4");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Disable spawn for this test
        game.setBoardFixture(new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Move left which is a no-op
        assertFalse(game.move(Main.Direction.LEFT), "Board should not have changed");

        // Expected board after no-op move
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        // Verify board remains unchanged
        int[][] board = game.getBoard();
        assertArrayEquals(expectedBoard, board, "Board state after no-op move left should remain the same");

        // Verify score remains unchanged
        assertEquals(0, game.getScore(), "Score should be 0 after a no-op move");
    }

    @Test
    public void testWinDetection() {
        // Disable spawn for this test
        game.setBoardFixture(new int[][]{
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        }, false);

        // Check if the game is won
        assertTrue(game.isWon(), "Game should be won if a tile with value 2048 exists");
    }
}